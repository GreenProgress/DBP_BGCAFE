package bgcafe.repository;

import bgcafe.domain.GradeHistory;
import bgcafe.domain.PaymentHistory;

import java.util.List;

public interface MemberDetailRepository {
    List<PaymentHistory> findPayments(int memberId);        // 이용기록과 청구서 조인
    List<GradeHistory> findGradeHistories(int memberId);
}
