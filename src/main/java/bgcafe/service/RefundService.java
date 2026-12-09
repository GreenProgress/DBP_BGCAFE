package bgcafe.service;

import bgcafe.repository.RefundRepository;
import jakarta.transaction.Transactional;

// SpringConfig에서 @Bean으로 등록한다.
@Transactional
public class RefundService {
    private final RefundRepository refundRepository;

    public RefundService(RefundRepository refundRepository) {
        this.refundRepository = refundRepository;
    }

    // 환불
    public void refund(int invoiceId) {
        int count;
        try {
            count = refundRepository.refund(invoiceId);
        } catch (RuntimeException e) {
            String message = OracleMessage.find(e);
            if (message == null) {
                throw e;
            }
            throw new IllegalStateException(message);
        }
        if (count == 0) {
            throw new IllegalStateException("이미 환불되었거나 존재하지 않는 청구서입니다.");
        }
    }
}
