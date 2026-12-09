package bgcafe.repository;

import bgcafe.domain.GradeHistory;
import bgcafe.domain.PaymentHistory;
import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcMemberDetailRepository implements MemberDetailRepository {
    private final DataSource dataSource;

    public JdbcMemberDetailRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<PaymentHistory> findPayments(int memberId) {
        String sql = "SELECT R.기록번호, R.이용날짜, R.이용시작시각, R.이용종료시각, R.이용시간, R.테이블번호, R.요금제이름, "
                + "C.청구번호, C.결제수단, C.결제시각, C.최종요금, C.사용포인트, C.적립포인트, C.최종결제금액, C.결제상태 "
                + "FROM 이용기록 R, 청구서 C "
                + "WHERE R.기록번호 = C.기록번호 AND R.회원번호 = ? "
                + "ORDER BY C.청구번호 DESC";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, memberId);
            rs = pstmt.executeQuery();
            List<PaymentHistory> payments = new ArrayList<>();
            while (rs.next()) {
                payments.add(toPaymentHistory(rs));
            }
            return payments;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    @Override
    public List<GradeHistory> findGradeHistories(int memberId) {
        String sql = "SELECT * FROM 등급변경이력 WHERE 회원번호 = ? ORDER BY 이력번호 DESC";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, memberId);
            rs = pstmt.executeQuery();
            List<GradeHistory> histories = new ArrayList<>();
            while (rs.next()) {
                histories.add(toGradeHistory(rs));
            }
            return histories;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        } finally {
            close(conn, pstmt, rs);
        }
    }

    private PaymentHistory toPaymentHistory(ResultSet rs) throws SQLException {
        PaymentHistory payment = new PaymentHistory();
        payment.setRecordId(rs.getInt("기록번호"));
        payment.setUseDate(rs.getDate("이용날짜"));
        payment.setStartTime(rs.getTimestamp("이용시작시각"));
        payment.setEndTime(rs.getTimestamp("이용종료시각"));
        payment.setMinutes(rs.getInt("이용시간"));
        payment.setTableNo(rs.getInt("테이블번호"));
        payment.setPlanName(rs.getString("요금제이름"));
        payment.setInvoiceId(rs.getInt("청구번호"));
        payment.setPayMethod(rs.getString("결제수단"));
        payment.setPayTime(rs.getTimestamp("결제시각"));
        payment.setTotalFee(rs.getInt("최종요금"));
        payment.setUsedPoint(rs.getInt("사용포인트"));
        payment.setEarnedPoint(rs.getInt("적립포인트"));
        payment.setPaidAmount(rs.getInt("최종결제금액"));
        payment.setPayStatus(rs.getString("결제상태"));
        return payment;
    }

    private GradeHistory toGradeHistory(ResultSet rs) throws SQLException {
        GradeHistory history = new GradeHistory();
        history.setId(rs.getInt("이력번호"));
        history.setMemberId(rs.getInt("회원번호"));
        history.setOldGrade(rs.getString("이전등급"));
        history.setNewGrade(rs.getString("변경등급"));
        history.setChangedAt(rs.getTimestamp("변경일시"));
        history.setReason(rs.getString("변경사유"));
        return history;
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
