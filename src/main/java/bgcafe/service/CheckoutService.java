package bgcafe.service;

import bgcafe.domain.CheckoutResult;
import bgcafe.repository.CheckoutRepository;
import jakarta.transaction.Transactional;

// SpringConfig에서 @Bean으로 등록한다.
@Transactional
public class CheckoutService {
    private final CheckoutRepository checkoutRepository;

    public CheckoutService(CheckoutRepository checkoutRepository) {
        this.checkoutRepository = checkoutRepository;
    }

    // 퇴장/정산
    public CheckoutResult checkout(int recordId, String payMethod, int usedPoint) {
        try {
            return checkoutRepository.checkout(recordId, payMethod, usedPoint);
        } catch (RuntimeException e) {
            String message = OracleMessage.find(e);
            if (message == null) {
                throw e;
            }
            throw new IllegalStateException(message);
        }
    }
}
