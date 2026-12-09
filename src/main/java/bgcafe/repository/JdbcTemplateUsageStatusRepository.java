package bgcafe.repository;

import bgcafe.domain.UsageStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import javax.sql.DataSource;
import java.util.List;

public class JdbcTemplateUsageStatusRepository implements UsageStatusRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcTemplateUsageStatusRepository(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<UsageStatus> findCurrent() {
        String sql = "SELECT R.기록번호, R.이용날짜, R.이용시작시각, M.회원번호, M.회원이름, M.회원등급, M.포인트, "
                + "T.테이블번호, T.수용인원, P.요금제이름, P.기본금액 "
                + "FROM 이용기록 R, 회원 M, 테이블 T, 요금제 P "
                + "WHERE R.회원번호 = M.회원번호 AND R.테이블번호 = T.테이블번호 AND R.요금제이름 = P.요금제이름 "
                + "AND R.이용종료시각 IS NULL "
                + "ORDER BY R.기록번호";
        return jdbcTemplate.query(sql, usageStatusRowMapper());
    }

    private RowMapper<UsageStatus> usageStatusRowMapper() {
        return (rs, rowNum) -> {
            UsageStatus usage = new UsageStatus();
            usage.setRecordId(rs.getInt("기록번호"));
            usage.setMemberId(rs.getInt("회원번호"));
            usage.setMemberName(rs.getString("회원이름"));
            usage.setGrade(rs.getString("회원등급"));
            usage.setPoint(rs.getInt("포인트"));
            usage.setTableNo(rs.getInt("테이블번호"));
            usage.setCapacity(rs.getInt("수용인원"));
            usage.setPlanName(rs.getString("요금제이름"));
            usage.setBasePrice(rs.getInt("기본금액"));
            usage.setUseDate(rs.getDate("이용날짜"));
            usage.setStartTime(rs.getTimestamp("이용시작시각"));
            return usage;
        };
    }
}
