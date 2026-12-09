package bgcafe.service;

import bgcafe.domain.SalesRow;
import bgcafe.domain.SalesSearch;
import bgcafe.repository.SalesRepository;
import jakarta.transaction.Transactional;

import java.util.List;

// SpringConfig에서 @Bean으로 등록한다.
@Transactional
public class SalesService {
    private final SalesRepository salesRepository;

    public SalesService(SalesRepository salesRepository) {
        this.salesRepository = salesRepository;
    }

    // 매출 조회
    public List<SalesRow> findSales(SalesSearch search) {
        String start = search.getStartDate();
        String end = search.getEndDate();
        // 2026-01-31 형태라서 글자 순서가 곧 날짜 순서이다.
        if (start != null && !start.isEmpty() && end != null && !end.isEmpty() && start.compareTo(end) > 0) {
            throw new IllegalStateException("시작일은 종료일보다 늦을 수 없습니다.");
        }
        return salesRepository.findSales(search);
    }
}
