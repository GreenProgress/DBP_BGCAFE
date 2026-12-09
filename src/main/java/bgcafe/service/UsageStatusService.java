package bgcafe.service;

import bgcafe.domain.UsageStatus;
import bgcafe.repository.UsageStatusRepository;
import jakarta.transaction.Transactional;

import java.util.List;

// SpringConfig에서 @Bean으로 등록한다.
@Transactional
public class UsageStatusService {
    private final UsageStatusRepository usageStatusRepository;

    public UsageStatusService(UsageStatusRepository usageStatusRepository) {
        this.usageStatusRepository = usageStatusRepository;
    }

    // 현재 이용 현황 조회
    public List<UsageStatus> findCurrentUsages() {
        return usageStatusRepository.findCurrent();
    }
}
