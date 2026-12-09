package bgcafe.repository;

import bgcafe.domain.Menu;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class JdbcTemplateMenuRepository implements MenuRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcTemplateMenuRepository(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public List<Menu> findAll() {
        return jdbcTemplate.query("SELECT * FROM 메뉴 WHERE 삭제여부 = 'F' ORDER BY 메뉴번호", menuRowMapper());
    }

    @Override
    public Optional<Menu> findById(int id) {
        List<Menu> result = jdbcTemplate.query("SELECT * FROM 메뉴 WHERE 메뉴번호 = ?", menuRowMapper(), id);
        return result.stream().findAny();
    }

    @Override
    public void save(Menu menu) {
        SimpleJdbcInsert jdbcInsert = new SimpleJdbcInsert(jdbcTemplate);
        jdbcInsert.withTableName("메뉴");
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("메뉴번호", menu.getId());
        parameters.put("메뉴이름", menu.getName());
        parameters.put("카테고리", menu.getCategory());
        parameters.put("메뉴가격", menu.getPrice());
        parameters.put("재고수량", menu.getStock());
        parameters.put("삭제여부", menu.getDeleted());
        jdbcInsert.execute(parameters);
    }

    @Override
    public void update(Menu menu) {
        jdbcTemplate.update("UPDATE 메뉴 SET 메뉴이름 = ?, 카테고리 = ?, 메뉴가격 = ?, 재고수량 = ? WHERE 메뉴번호 = ?",
                menu.getName(), menu.getCategory(), menu.getPrice(), menu.getStock(), menu.getId());
    }

    @Override
    public void delete(int id) {
        jdbcTemplate.update("UPDATE 메뉴 SET 삭제여부 = 'T' WHERE 메뉴번호 = ?", id);
    }

    private RowMapper<Menu> menuRowMapper() {
        return (rs, rowNum) -> {
            Menu menu = new Menu();
            menu.setId(rs.getInt("메뉴번호"));
            menu.setName(rs.getString("메뉴이름"));
            menu.setCategory(rs.getString("카테고리"));
            menu.setPrice(rs.getInt("메뉴가격"));
            menu.setStock(rs.getInt("재고수량"));
            menu.setDeleted(rs.getString("삭제여부"));
            return menu;
        };
    }
}
