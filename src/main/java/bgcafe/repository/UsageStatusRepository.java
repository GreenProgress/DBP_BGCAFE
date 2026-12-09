package bgcafe.repository;

import bgcafe.domain.UsageStatus;

import java.util.List;

public interface UsageStatusRepository {
    List<UsageStatus> findCurrent();   // 이용종료시각이 없는 기록 = 이용 중
}
