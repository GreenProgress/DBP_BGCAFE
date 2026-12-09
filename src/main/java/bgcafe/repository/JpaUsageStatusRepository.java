package bgcafe.repository;

import bgcafe.domain.CafeTable;
import bgcafe.domain.Member;
import bgcafe.domain.PricePlan;
import bgcafe.domain.UsageRecord;
import bgcafe.domain.UsageStatus;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public class JpaUsageStatusRepository implements UsageStatusRepository {
    private final EntityManager em;

    public JpaUsageStatusRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<UsageStatus> findCurrent() {
        List<UsageRecord> records = em.createQuery(
                        "select r from UsageRecord r where r.endTime is null order by r.id", UsageRecord.class)
                .getResultList();

        // 이용기록에 적힌 회원번호, 테이블번호, 요금제이름으로 나머지 정보를 찾는다.
        List<UsageStatus> usages = new ArrayList<>();
        for (UsageRecord record : records) {
            Member member = em.find(Member.class, record.getMemberId());
            CafeTable table = em.find(CafeTable.class, record.getTableNo());
            PricePlan plan = em.find(PricePlan.class, record.getPlanName());

            UsageStatus usage = new UsageStatus();
            usage.setRecordId(record.getId());
            usage.setMemberId(member.getId());
            usage.setMemberName(member.getName());
            usage.setGrade(member.getGrade());
            usage.setPoint(member.getPoint());
            usage.setTableNo(table.getId());
            usage.setCapacity(table.getCapacity());
            usage.setPlanName(plan.getName());
            usage.setBasePrice(plan.getBasePrice());
            usage.setUseDate(record.getUseDate());
            usage.setStartTime(record.getStartTime());
            usages.add(usage);
        }
        return usages;
    }
}
