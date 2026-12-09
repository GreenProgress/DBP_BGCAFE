package bgcafe.repository;

import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcRefundRepository implements RefundRepository {
    private final DataSource dataSource;

    public JdbcRefundRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // 결제상태가 바뀌면 트리거가 회원의 방문횟수·누적결제금액·포인트·등급을 되돌린다.
    @Override
    public int refund(int invoiceId) {
        String sql = "UPDATE 청구서 SET 결제상태 = '환불' WHERE 청구번호 = ? AND 결제상태 = '완료'";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, invoiceId);
            return pstmt.executeUpdate();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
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
