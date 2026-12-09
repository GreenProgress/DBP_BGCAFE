package bgcafe.repository;

import bgcafe.domain.CheckoutResult;

public interface CheckoutRepository {
    CheckoutResult checkout(int recordId, String payMethod, int usedPoint);
}
