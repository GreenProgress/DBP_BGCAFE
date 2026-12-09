package bgcafe.domain;

// 매출 조회 조건 (날짜는 2026-01-31 형태의 문자열)
public class SalesSearch {
    private String startDate;   // 시작일
    private String endDate;   // 종료일
    private String payMethod;   // 결제수단
    private String groupType = "month";   // 집계기준 : day(일별), month(월별), plan(요금제별)

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getPayMethod() {
        return payMethod;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    public String getGroupType() {
        return groupType;
    }

    public void setGroupType(String groupType) {
        this.groupType = groupType;
    }
}
