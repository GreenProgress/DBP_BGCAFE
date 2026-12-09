package bgcafe.repository;

import bgcafe.domain.Member;
import bgcafe.domain.MemberSearch;
import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcMemberRepository implements MemberRepository {
    private final DataSource dataSource;

    public JdbcMemberRepository(DataSource dataSource) {
        this.dataSource = dataSource;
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

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }
            rs = pstmt.executeQuery();
            List<Member> members = new ArrayList<>();
            while (rs.next()) {
                members.add(toMember(rs));
            }
            return members;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public Optional<Member> findById(int id) {
        String sql = "SELECT * FROM 회원 WHERE 회원번호 = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(toMember(rs));
            }
            return Optional.empty();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void save(Member member) {
        String sql = "INSERT INTO 회원 (회원번호, 회원이름, 생년월일, 전화번호, 나이, 가입일자, "
                + "총방문횟수, 누적결제금액, 탈퇴여부, 회원등급, 포인트) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, member.getId());
            pstmt.setString(2, member.getName());
            pstmt.setDate(3, member.getBirthDate());
            pstmt.setString(4, member.getPhone());
            pstmt.setInt(5, member.getAge());
            pstmt.setDate(6, member.getJoinDate());
            pstmt.setInt(7, member.getVisitCount());
            pstmt.setInt(8, member.getTotalPaid());
            pstmt.setString(9, member.getWithdrawn());
            pstmt.setString(10, member.getGrade());
            pstmt.setInt(11, member.getPoint());
            pstmt.executeUpdate();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void update(Member member) {
        String sql = "UPDATE 회원 SET 회원이름 = ?, 생년월일 = ?, 전화번호 = ?, 나이 = ? WHERE 회원번호 = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, member.getName());
            pstmt.setDate(2, member.getBirthDate());
            pstmt.setString(3, member.getPhone());
            pstmt.setInt(4, member.getAge());
            pstmt.setInt(5, member.getId());
            pstmt.executeUpdate();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void withdraw(int id) {
        String sql = "UPDATE 회원 SET 탈퇴여부 = 'T' WHERE 회원번호 = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    // 조회 결과 한 줄을 Member 객체로 바꾼다.
    private Member toMember(ResultSet rs) throws SQLException {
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
    }

    private Connection getConnection() {
        return DataSourceUtils.getConnection(dataSource);
    }

    private void close(Connection conn, PreparedStatement pstmt, ResultSet rs) {
        // rs, pstmt, conn 순서대로 해제
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (pstmt != null) {
                pstmt.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (conn != null) {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
