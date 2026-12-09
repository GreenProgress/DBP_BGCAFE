package bgcafe.repository;

public interface RefundRepository {
    // 결제상태를 '환불'로 바꾸고, 바뀐 청구서 수를 돌려준다. (0이면 환불할 청구서가 없음)
    int refund(int invoiceId);
}
