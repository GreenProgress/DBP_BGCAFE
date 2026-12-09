package bgcafe.repository;

import bgcafe.domain.SalesRow;
import bgcafe.domain.SalesSearch;

import java.util.List;

public interface SalesRepository {
    List<SalesRow> findSales(SalesSearch search);   // 환불된 청구서는 제외하고 집계
}
