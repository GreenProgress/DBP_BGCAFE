package bgcafe.repository;

import bgcafe.domain.GradeHistory;
import bgcafe.domain.Invoice;
import bgcafe.domain.PaymentHistory;
import bgcafe.domain.UsageRecord;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public class JpaMemberDetailRepository implements MemberDetailRepository {
    private final EntityManager em;

    public JpaMemberDetailRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<PaymentHistory> findPayments(int memberId) {
        // 이용기록과 조인해서 이 회원의 청구서만 조회한다.
        List<Invoice> invoices = em.createQuery("select c from UsageRecord r, Invoice c "
                        + "where r.id = c.recordId and r.memberId = :memberId "
                        + "order by c.id desc", Invoice.class)
                .setParameter("memberId", memberId)
                .getResultList();

        List<PaymentHistory> payments = new ArrayList<>();
        for (Invoice invoice : invoices) {
            UsageRecord record = em.find(UsageRecord.class, invoice.getRecordId());
            payments.add(toPaymentHistory(record, invoice));
        }
        return payments;
    }

    @Override
    public List<GradeHistory> findGradeHistories(int memberId) {
        return em.createQuery("select g from GradeHistory g where g.memberId = :memberId order by g.id desc",
                        GradeHistory.class)
                .setParameter("memberId", memberId)
                .getResultList();
    }

    private PaymentHistory toPaymentHistory(UsageRecord record, Invoice invoice) {
        PaymentHistory payment = new PaymentHistory();
        payment.setRecordId(record.getId());
        payment.setUseDate(record.getUseDate());
        payment.setStartTime(record.getStartTime());
        payment.setEndTime(record.getEndTime());
        payment.setMinutes(record.getMinutes());
        payment.setTableNo(record.getTableNo());
        payment.setPlanName(record.getPlanName());
        payment.setInvoiceId(invoice.getId());
        payment.setPayMethod(invoice.getPayMethod());
        payment.setPayTime(invoice.getPayTime());
        payment.setTotalFee(invoice.getTotalFee());
        payment.setUsedPoint(invoice.getUsedPoint());
        payment.setEarnedPoint(invoice.getEarnedPoint());
        payment.setPaidAmount(invoice.getPaidAmount());
        payment.setPayStatus(invoice.getPayStatus());
        return payment;
    }
}
