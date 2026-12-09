package bgcafe.repository;

import bgcafe.domain.UsageStatus;
import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcUsageStatusRepository implements UsageStatusRepository {
    private final DataSource dataSource;

    public JdbcUsageStatusRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<UsageStatus> findCurrent() {
        String sql = "SELECT R.기록번호, R.이용날짜, R.이용시작시각, M.회원번호, M.회원이름, M.회원등급, M.포인트, "
                + "T.테이블번호, T.수용인원, P.요금제이름, P.기본금액 "
                + "FROM 이용기록 R, 회원 M, 테이블 T, 요금제 P "
                + "WHERE R.회원번호 = M.회원번호 AND R.테이블번호 = T.테이블번호 AND R.요금제이름 = P.요금제이름 "
                + "AND R.이용종료시각 IS NULL "
                + "ORDER BY R.기록번호";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            List<UsageStatus> usages = new ArrayList<>();
            while (rs.next()) {
                usages.add(toUsageStatus(rs));
            }
            return usages;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    private UsageStatus toUsageStatus(ResultSet rs) throws SQLException {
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
