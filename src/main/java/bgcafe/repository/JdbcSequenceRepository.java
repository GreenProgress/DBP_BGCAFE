package bgcafe.repository;

import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcSequenceRepository implements SequenceRepository {
    private final DataSource dataSource;

    public JdbcSequenceRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public int nextMemberId() {
        return next("SELECT 회원SEQ.NEXTVAL FROM DUAL");
    }

    @Override
    public int nextMenuId() {
        return next("SELECT 메뉴SEQ.NEXTVAL FROM DUAL");
    }

    @Override
    public int nextGameId() {
        return next("SELECT 보드게임SEQ.NEXTVAL FROM DUAL");
    }

    private int next(String sql) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            rs.next();
            return rs.getInt(1);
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
