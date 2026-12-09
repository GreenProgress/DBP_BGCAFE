package bgcafe.repository;

import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

public class JdbcTemplateRefundRepository implements RefundRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcTemplateRefundRepository(DataSource dataSource) {
        jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public int refund(int invoiceId) {
        return jdbcTemplate.update("UPDATE 청구서 SET 결제상태 = '환불' WHERE 청구번호 = ? AND 결제상태 = '완료'", invoiceId);
    }
}
