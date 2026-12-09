package bgcafe.repository;

import bgcafe.domain.BoardGame;
import bgcafe.domain.GameSearch;
import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcBoardGameRepository implements BoardGameRepository {
    private final DataSource dataSource;

    public JdbcBoardGameRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<BoardGame> search(GameSearch search) {
        String sql = "SELECT B.등록번호, B.게임이름, B.최소적정인원, B.최대적정인원, B.제작사, B.삭제여부, "
                + "(SELECT LISTAGG(G.장르, ', ') WITHIN GROUP (ORDER BY G.장르) "
                + "FROM 보드게임장르 G WHERE G.등록번호 = B.등록번호) AS 장르목록, "
                + "CASE WHEN EXISTS (SELECT * FROM 대여 D WHERE D.등록번호 = B.등록번호 AND D.반납시각 IS NULL) "
                + "THEN 'T' ELSE 'F' END AS 대여중 "
                + "FROM 보드게임 B WHERE B.삭제여부 = 'F'";
        // 입력된 조건만 WHERE 절에 붙이는 동적 SQL
        List<Object> params = new ArrayList<>();
        if (search.getPlayers() != null) {
            sql += " AND B.최소적정인원 <= ? AND B.최대적정인원 >= ?";
            params.add(search.getPlayers());
            params.add(search.getPlayers());
        }
        if (!search.getGenres().isEmpty()) {
            // 선택한 장르 수만큼 ?를 붙인다. 하나라도 해당하면 검색된다.
            String marks = "?";
            for (int i = 1; i < search.getGenres().size(); i++) {
                marks += ", ?";
            }
            sql += " AND B.등록번호 IN (SELECT 등록번호 FROM 보드게임장르 WHERE 장르 IN (" + marks + "))";
            params.addAll(search.getGenres());
        }
        if (search.getName() != null && !search.getName().isEmpty()) {
            sql += " AND B.게임이름 LIKE ?";
            params.add("%" + search.getName() + "%");
        }
        if (search.getMaker() != null && !search.getMaker().isEmpty()) {
            sql += " AND B.제작사 LIKE ?";
            params.add("%" + search.getMaker() + "%");
        }
        if ("T".equals(search.getAvailable())) {
            sql += " AND NOT EXISTS (SELECT * FROM 대여 D WHERE D.등록번호 = B.등록번호 AND D.반납시각 IS NULL)";
        }
        sql += " ORDER BY B.등록번호";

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
            List<BoardGame> games = new ArrayList<>();
            while (rs.next()) {
                BoardGame game = toBoardGame(rs);
                game.setGenreText(rs.getString("장르목록"));
                game.setRented(rs.getString("대여중"));
                games.add(game);
            }
            return games;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public Optional<BoardGame> findById(int id) {
        String sql = "SELECT * FROM 보드게임 WHERE 등록번호 = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(toBoardGame(rs));
            }
            return Optional.empty();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void save(BoardGame game) {
        String sql = "INSERT INTO 보드게임 (등록번호, 게임이름, 최소적정인원, 최대적정인원, 제작사, 삭제여부) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, game.getId());
            pstmt.setString(2, game.getName());
            pstmt.setInt(3, game.getMinPlayers());
            pstmt.setInt(4, game.getMaxPlayers());
            pstmt.setString(5, game.getMaker());
            pstmt.setString(6, game.getDeleted());
            pstmt.executeUpdate();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void update(BoardGame game) {
        String sql = "UPDATE 보드게임 SET 게임이름 = ?, 최소적정인원 = ?, 최대적정인원 = ?, 제작사 = ? WHERE 등록번호 = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, game.getName());
            pstmt.setInt(2, game.getMinPlayers());
            pstmt.setInt(3, game.getMaxPlayers());
            pstmt.setString(4, game.getMaker());
            pstmt.setInt(5, game.getId());
            pstmt.executeUpdate();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "UPDATE 보드게임 SET 삭제여부 = 'T' WHERE 등록번호 = ?";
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

    @Override
    public List<String> findGenres(int id) {
        String sql = "SELECT 장르 FROM 보드게임장르 WHERE 등록번호 = ? ORDER BY 장르";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            List<String> genres = new ArrayList<>();
            while (rs.next()) {
                genres.add(rs.getString("장르"));
            }
            return genres;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void saveGenre(int id, String genre) {
        String sql = "INSERT INTO 보드게임장르 (등록번호, 장르) VALUES (?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.setString(2, genre);
            pstmt.executeUpdate();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public void deleteGenres(int id) {
        String sql = "DELETE FROM 보드게임장르 WHERE 등록번호 = ?";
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

    // 조회 결과 한 줄을 BoardGame 객체로 바꾼다.
    private BoardGame toBoardGame(ResultSet rs) throws SQLException {
        BoardGame game = new BoardGame();
        game.setId(rs.getInt("등록번호"));
        game.setName(rs.getString("게임이름"));
        game.setMinPlayers(rs.getInt("최소적정인원"));
        game.setMaxPlayers(rs.getInt("최대적정인원"));
        game.setMaker(rs.getString("제작사"));
        game.setDeleted(rs.getString("삭제여부"));
        return game;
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
