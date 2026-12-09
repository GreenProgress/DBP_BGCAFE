package bgcafe.repository;

import bgcafe.domain.SalesRow;
import bgcafe.domain.SalesSearch;
import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcSalesRepository implements SalesRepository {
    private final DataSource dataSource;

    public JdbcSalesRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<SalesRow> findSales(SalesSearch search) {
        // 집계기준에 따라 묶을 값을 정한다. (사용자가 입력한 글자를 SQL에 그대로 붙이지 않는다)
        String group = "TO_CHAR(C.결제시각, 'YYYY-MM')";
        if ("day".equals(search.getGroupType())) {
            group = "TO_CHAR(C.결제시각, 'YYYY-MM-DD')";
        } else if ("plan".equals(search.getGroupType())) {
            group = "R.요금제이름";
        }

        // ROLLUP이 만든 소계·합계 줄은 묶은 값이 NULL이다.
        String sql = "SELECT CASE WHEN " + group + " IS NULL THEN '합계' ELSE " + group + " END AS 집계구분, "
                + "CASE WHEN " + group + " IS NULL THEN '' "
                + "WHEN C.결제수단 IS NULL THEN '소계' ELSE C.결제수단 END AS 결제구분, "
                + "COUNT(*) AS 결제건수, SUM(C.최종요금) AS 최종요금합계, "
                + "SUM(C.사용포인트) AS 사용포인트합계, SUM(C.최종결제금액) AS 결제금액합계 "
                + "FROM 청구서 C, 이용기록 R "
                + "WHERE C.기록번호 = R.기록번호 AND C.결제상태 = '완료'";
        // 입력된 조건만 WHERE 절에 붙이는 동적 SQL
        List<Object> params = new ArrayList<>();
        if (search.getStartDate() != null && !search.getStartDate().isEmpty()) {
            sql += " AND C.결제시각 >= TO_DATE(?, 'YYYY-MM-DD')";
            params.add(search.getStartDate());
        }
        if (search.getEndDate() != null && !search.getEndDate().isEmpty()) {
            sql += " AND C.결제시각 < TO_DATE(?, 'YYYY-MM-DD') + 1";   // 종료일 하루 전체 포함
            params.add(search.getEndDate());
        }
        if (search.getPayMethod() != null && !search.getPayMethod().isEmpty()) {
            sql += " AND C.결제수단 = ?";
            params.add(search.getPayMethod());
        }
        // ROLLUP : 결제수단별 → 소계 → 전체 합계
        sql += " GROUP BY ROLLUP(" + group + ", C.결제수단)"
                + " ORDER BY " + group + " NULLS LAST, C.결제수단 NULLS LAST";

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
            List<SalesRow> rows = new ArrayList<>();
            while (rs.next()) {
                rows.add(toSalesRow(rs));
            }
            return rows;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    private SalesRow toSalesRow(ResultSet rs) throws SQLException {
        SalesRow row = new SalesRow();
        row.setGroupName(rs.getString("집계구분"));
        row.setPayMethod(rs.getString("결제구분"));
        row.setCount(rs.getInt("결제건수"));
        row.setTotalFee(rs.getInt("최종요금합계"));
        row.setUsedPoint(rs.getInt("사용포인트합계"));
        row.setPaidAmount(rs.getInt("결제금액합계"));
        return row;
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
