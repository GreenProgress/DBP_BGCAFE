package bgcafe.repository;

import bgcafe.domain.Member;
import bgcafe.domain.MemberSearch;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class JdbcTemplateMemberRepository implements MemberRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcTemplateMemberRepository(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Member> search(MemberSearch search) {
        // 입력된 조건만 WHERE 절에 붙이는 동적 SQL
        String sql = "SELECT * FROM 회원 WHERE 1 = 1";
        List<Object> params = new ArrayList<>();
        if (search.getName() != null && !search.getName().isEmpty()) {
            sql += " AND 회원이름 LIKE ?";
            params.add("%" + search.getName() + "%");
        }
        if (search.getPhone() != null && !search.getPhone().isEmpty()) {
            sql += " AND 전화번호 LIKE ?";
            params.add("%" + search.getPhone() + "%");
        }
        if (search.getGrade() != null && !search.getGrade().isEmpty()) {
            sql += " AND 회원등급 = ?";
            params.add(search.getGrade());
        }
        if (search.getWithdrawn() != null && !search.getWithdrawn().isEmpty()) {
            sql += " AND 탈퇴여부 = ?";
            params.add(search.getWithdrawn());
        }
        sql += " ORDER BY 회원번호";
        return jdbcTemplate.query(sql, memberRowMapper(), params.toArray());
    }

    @Override
    public Optional<Member> findById(int id) {
        List<Member> result = jdbcTemplate.query("SELECT * FROM 회원 WHERE 회원번호 = ?", memberRowMapper(), id);
        return result.stream().findAny();
    }

    @Override
    public void save(Member member) {
        SimpleJdbcInsert jdbcInsert = new SimpleJdbcInsert(jdbcTemplate);
        jdbcInsert.withTableName("회원");
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("회원번호", member.getId());
        parameters.put("회원이름", member.getName());
        parameters.put("생년월일", member.getBirthDate());
        parameters.put("전화번호", member.getPhone());
        parameters.put("나이", member.getAge());
        parameters.put("가입일자", member.getJoinDate());
        parameters.put("총방문횟수", member.getVisitCount());
        parameters.put("누적결제금액", member.getTotalPaid());
        parameters.put("탈퇴여부", member.getWithdrawn());
        parameters.put("회원등급", member.getGrade());
        parameters.put("포인트", member.getPoint());
        jdbcInsert.execute(parameters);
    }

    @Override
    public void update(Member member) {
        jdbcTemplate.update("UPDATE 회원 SET 회원이름 = ?, 생년월일 = ?, 전화번호 = ?, 나이 = ? WHERE 회원번호 = ?",
                member.getName(), member.getBirthDate(), member.getPhone(), member.getAge(), member.getId());
    }

    @Override
    public void withdraw(int id) {
        jdbcTemplate.update("UPDATE 회원 SET 탈퇴여부 = 'T' WHERE 회원번호 = ?", id);
    }

    private RowMapper<Member> memberRowMapper() {
        return (rs, rowNum) -> {
            Member member = new Member();
            member.setId(rs.getInt("회원번호"));
            member.setName(rs.getString("회원이름"));
            member.setBirthDate(rs.getDate("생년월일"));
            member.setPhone(rs.getString("전화번호"));
            member.setAge(rs.getInt("나이"));
            member.setJoinDate(rs.getDate("가입일자"));
            member.setVisitCount(rs.getInt("총방문횟수"));
            member.setTotalPaid(rs.getInt("누적결제금액"));
            member.setWithdrawn(rs.getString("탈퇴여부"));
            member.setGrade(rs.getString("회원등급"));
            member.setPoint(rs.getInt("포인트"));
            return member;
        };
    }
}
