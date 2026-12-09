package bgcafe.repository;

import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

public class JdbcTemplateSequenceRepository implements SequenceRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcTemplateSequenceRepository(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public int nextMemberId() {
        return jdbcTemplate.queryForObject("SELECT 회원SEQ.NEXTVAL FROM DUAL", Integer.class);
    }

    @Override
    public int nextMenuId() {
        return jdbcTemplate.queryForObject("SELECT 메뉴SEQ.NEXTVAL FROM DUAL", Integer.class);
    }

    @Override
    public int nextGameId() {
        return jdbcTemplate.queryForObject("SELECT 보드게임SEQ.NEXTVAL FROM DUAL", Integer.class);
    }
}
