package bgcafe.domain;

// 매출 집계 한 줄 (소계·합계 줄 포함)
public class SalesRow {
    private String groupName;   // 날짜, 월 또는 요금제이름. 마지막 줄은 '합계'
    private String payMethod;   // 결제수단. 소계 줄은 '소계'
    private Integer count;   // 결제건수
    private Integer totalFee;   // 최종요금 합계
    private Integer usedPoint;   // 사용포인트 합계
    private Integer paidAmount;   // 최종결제금액 합계

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getPayMethod() {
        return payMethod;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public Integer getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(Integer totalFee) {
        this.totalFee = totalFee;
    }

    public Integer getUsedPoint() {
        return usedPoint;
    }

    public void setUsedPoint(Integer usedPoint) {
        this.usedPoint = usedPoint;
    }

    public Integer getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(Integer paidAmount) {
        this.paidAmount = paidAmount;
    }
}
