package bgcafe.repository;

import bgcafe.domain.Menu;
import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcMenuRepository implements MenuRepository {
    private final DataSource dataSource;

    public JdbcMenuRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Menu> findAll() {
        String sql = "SELECT * FROM 메뉴 WHERE 삭제여부 = 'F' ORDER BY 메뉴번호";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            List<Menu> menus = new ArrayList<>();
            while (rs.next()) {
                menus.add(toMenu(rs));
            }
            return menus;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public Optional<Menu> findById(int id) {
        String sql = "SELECT * FROM 메뉴 WHERE 메뉴번호 = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(toMenu(rs));
            }
            return Optional.empty();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void save(Menu menu) {
        String sql = "INSERT INTO 메뉴 (메뉴번호, 메뉴이름, 카테고리, 메뉴가격, 재고수량, 삭제여부) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, menu.getId());
            pstmt.setString(2, menu.getName());
            pstmt.setString(3, menu.getCategory());
            pstmt.setInt(4, menu.getPrice());
            pstmt.setInt(5, menu.getStock());
            pstmt.setString(6, menu.getDeleted());
            pstmt.executeUpdate();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void update(Menu menu) {
        String sql = "UPDATE 메뉴 SET 메뉴이름 = ?, 카테고리 = ?, 메뉴가격 = ?, 재고수량 = ? WHERE 메뉴번호 = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, menu.getName());
            pstmt.setString(2, menu.getCategory());
            pstmt.setInt(3, menu.getPrice());
            pstmt.setInt(4, menu.getStock());
            pstmt.setInt(5, menu.getId());
            pstmt.executeUpdate();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "UPDATE 메뉴 SET 삭제여부 = 'T' WHERE 메뉴번호 = ?";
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

    // 조회 결과 한 줄을 Menu 객체로 바꾼다.
    private Menu toMenu(ResultSet rs) throws SQLException {
        Menu menu = new Menu();
        menu.setId(rs.getInt("메뉴번호"));
        menu.setName(rs.getString("메뉴이름"));
        menu.setCategory(rs.getString("카테고리"));
        menu.setPrice(rs.getInt("메뉴가격"));
        menu.setStock(rs.getInt("재고수량"));
        menu.setDeleted(rs.getString("삭제여부"));
        return menu;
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
