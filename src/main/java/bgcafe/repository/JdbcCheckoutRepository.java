package bgcafe.repository;

import bgcafe.domain.CheckoutResult;
import oracle.jdbc.OracleTypes;
import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class JdbcCheckoutRepository implements CheckoutRepository {
    private final DataSource dataSource;

    public JdbcCheckoutRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // 저장 프로시저 SP_이용종료를 호출한다. (청구서 INSERT → 연쇄 트리거까지 실행됨)
    @Override
    public CheckoutResult checkout(int recordId, String payMethod, int usedPoint) {
        String sql = "{call SP_이용종료(?, ?, ?, ?, ?)}";
        Connection conn = null;
        CallableStatement cstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            cstmt = conn.prepareCall(sql);
            cstmt.setInt(1, recordId);
            cstmt.setString(2, payMethod);
            cstmt.setInt(3, usedPoint);
            cstmt.registerOutParameter(4, Types.INTEGER);       // 청구번호
            cstmt.registerOutParameter(5, OracleTypes.CURSOR);  // 정산 명세
            cstmt.executeQuery();

            int invoiceId = cstmt.getInt(4);
            rs = (ResultSet) cstmt.getObject(5);
            if (rs.next()) {
                return toCheckoutResult(rs);
            }
            throw new IllegalStateException("정산 명세를 찾을 수 없습니다. (청구번호 " + invoiceId + ")");
        } catch (SQLException e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, cstmt, rs);
        }
    }

    // 명세 커서 한 줄을 CheckoutResult 객체로 바꾼다.
    private CheckoutResult toCheckoutResult(ResultSet rs) throws SQLException {
        CheckoutResult result = new CheckoutResult();
        result.setInvoiceId(rs.getInt("청구번호"));
        result.setRecordId(rs.getInt("기록번호"));
        result.setMemberId(rs.getInt("회원번호"));
        result.setMemberName(rs.getString("회원이름"));
        result.setPlanName(rs.getString("요금제이름"));
        result.setStartTime(rs.getTimestamp("이용시작시각"));
        result.setEndTime(rs.getTimestamp("이용종료시각"));
        result.setMinutes(rs.getInt("이용시간"));
        result.setReturnedGames(rs.getInt("반납게임수"));
        result.setUseFee(rs.getInt("이용요금"));
        result.setMenuFee(rs.getInt("메뉴금액"));
        result.setTotalFee(rs.getInt("최종요금"));
        result.setGrade(rs.getString("적용등급"));
        result.setDiscount(rs.getInt("할인금액"));
        result.setUsedPoint(rs.getInt("사용포인트"));
        result.setEarnedPoint(rs.getInt("적립포인트"));
        result.setPaidAmount(rs.getInt("최종결제금액"));
        result.setPayMethod(rs.getString("결제수단"));
        result.setPayTime(rs.getTimestamp("결제시각"));
        result.setNewGrade(rs.getString("결제후등급"));
        result.setRemainPoint(rs.getInt("잔여포인트"));
        return result;
    }

    private Connection getConnection() {
        return DataSourceUtils.getConnection(dataSource);
    }

    private void close(Connection conn, CallableStatement cstmt, ResultSet rs) {
        // rs, cstmt, conn 순서대로 해제
        try {
            if (rs != null) {
                rs.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (cstmt != null) {
                cstmt.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (conn != null) {
            DataSourceUtils.releaseConnection(conn, dataSource);
        }
    }
}
