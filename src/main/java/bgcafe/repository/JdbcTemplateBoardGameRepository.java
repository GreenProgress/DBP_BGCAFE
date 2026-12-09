package bgcafe.repository;

import bgcafe.domain.BoardGame;
import bgcafe.domain.GameSearch;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;

import javax.sql.DataSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class JdbcTemplateBoardGameRepository implements BoardGameRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcTemplateBoardGameRepository(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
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
        return jdbcTemplate.query(sql, gameListRowMapper(), params.toArray());
    }

    @Override
    public Optional<BoardGame> findById(int id) {
        List<BoardGame> result = jdbcTemplate.query("SELECT * FROM 보드게임 WHERE 등록번호 = ?", boardGameRowMapper(), id);
        return result.stream().findAny();
    }

    @Override
    public void save(BoardGame game) {
        SimpleJdbcInsert jdbcInsert = new SimpleJdbcInsert(jdbcTemplate);
        jdbcInsert.withTableName("보드게임");
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("등록번호", game.getId());
        parameters.put("게임이름", game.getName());
        parameters.put("최소적정인원", game.getMinPlayers());
        parameters.put("최대적정인원", game.getMaxPlayers());
        parameters.put("제작사", game.getMaker());
        parameters.put("삭제여부", game.getDeleted());
        jdbcInsert.execute(parameters);
    }

    @Override
    public void update(BoardGame game) {
        jdbcTemplate.update("UPDATE 보드게임 SET 게임이름 = ?, 최소적정인원 = ?, 최대적정인원 = ?, 제작사 = ? WHERE 등록번호 = ?",
                game.getName(), game.getMinPlayers(), game.getMaxPlayers(), game.getMaker(), game.getId());
    }

    @Override
    public void delete(int id) {
        jdbcTemplate.update("UPDATE 보드게임 SET 삭제여부 = 'T' WHERE 등록번호 = ?", id);
    }

    @Override
    public List<String> findGenres(int id) {
        return jdbcTemplate.query("SELECT 장르 FROM 보드게임장르 WHERE 등록번호 = ? ORDER BY 장르",
                genreRowMapper(), id);
    }

    @Override
    public void saveGenre(int id, String genre) {
        jdbcTemplate.update("INSERT INTO 보드게임장르 (등록번호, 장르) VALUES (?, ?)", id, genre);
    }

    @Override
    public void deleteGenres(int id) {
        jdbcTemplate.update("DELETE FROM 보드게임장르 WHERE 등록번호 = ?", id);
    }

    // 목록용 : 장르목록과 대여중 여부까지 담는다.
    private RowMapper<BoardGame> gameListRowMapper() {
        return (rs, rowNum) -> {
            BoardGame game = new BoardGame();
            game.setId(rs.getInt("등록번호"));
            game.setName(rs.getString("게임이름"));
            game.setMinPlayers(rs.getInt("최소적정인원"));
            game.setMaxPlayers(rs.getInt("최대적정인원"));
            game.setMaker(rs.getString("제작사"));
            game.setDeleted(rs.getString("삭제여부"));
            game.setGenreText(rs.getString("장르목록"));
            game.setRented(rs.getString("대여중"));
            return game;
        };
    }

    private RowMapper<BoardGame> boardGameRowMapper() {
        return (rs, rowNum) -> {
            BoardGame game = new BoardGame();
            game.setId(rs.getInt("등록번호"));
            game.setName(rs.getString("게임이름"));
            game.setMinPlayers(rs.getInt("최소적정인원"));
            game.setMaxPlayers(rs.getInt("최대적정인원"));
            game.setMaker(rs.getString("제작사"));
            game.setDeleted(rs.getString("삭제여부"));
            return game;
        };
    }

    private RowMapper<String> genreRowMapper() {
        return (rs, rowNum) -> {
            return rs.getString("장르");
        };
    }
}
