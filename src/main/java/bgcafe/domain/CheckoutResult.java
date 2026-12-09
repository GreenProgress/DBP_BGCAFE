package bgcafe.domain;

import java.sql.Timestamp;

// 정산 결과 (SP_이용종료가 돌려주는 명세 커서 한 줄)
public class CheckoutResult {
    private Integer invoiceId;   // 청구번호
    private Integer recordId;   // 기록번호
    private Integer memberId;   // 회원번호
    private String memberName;   // 회원이름
    private String planName;   // 요금제이름
    private Timestamp startTime;   // 이용시작시각
    private Timestamp endTime;   // 이용종료시각
    private Integer minutes;   // 이용시간
    private Integer returnedGames;   // 반납게임수
    private Integer useFee;   // 이용요금
    private Integer menuFee;   // 메뉴금액
    private Integer totalFee;   // 최종요금
    private String grade;   // 적용등급
    private Integer discount;   // 할인금액
    private Integer usedPoint;   // 사용포인트
    private Integer earnedPoint;   // 적립포인트
    private Integer paidAmount;   // 최종결제금액
    private String payMethod;   // 결제수단
    private Timestamp payTime;   // 결제시각
    private String newGrade;   // 결제후등급
    private Integer remainPoint;   // 잔여포인트

    public Integer getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Integer invoiceId) {
        this.invoiceId = invoiceId;
    }

    public Integer getRecordId() {
        return recordId;
    }

    public void setRecordId(Integer recordId) {
        this.recordId = recordId;
    }

    public Integer getMemberId() {
        return memberId;
    }

    public void setMemberId(Integer memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public Timestamp getStartTime() {
        return startTime;
    }

    public void setStartTime(Timestamp startTime) {
        this.startTime = startTime;
    }

    public Timestamp getEndTime() {
        return endTime;
    }

    public void setEndTime(Timestamp endTime) {
        this.endTime = endTime;
    }

    public Integer getMinutes() {
        return minutes;
    }

    public void setMinutes(Integer minutes) {
        this.minutes = minutes;
    }

    public Integer getReturnedGames() {
        return returnedGames;
    }

    public void setReturnedGames(Integer returnedGames) {
        this.returnedGames = returnedGames;
    }

    public Integer getUseFee() {
        return useFee;
    }

    public void setUseFee(Integer useFee) {
        this.useFee = useFee;
    }

    public Integer getMenuFee() {
        return menuFee;
    }

    public void setMenuFee(Integer menuFee) {
        this.menuFee = menuFee;
    }

    public Integer getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(Integer totalFee) {
        this.totalFee = totalFee;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }

    public Integer getUsedPoint() {
        return usedPoint;
    }

    public void setUsedPoint(Integer usedPoint) {
        this.usedPoint = usedPoint;
    }

    public Integer getEarnedPoint() {
        return earnedPoint;
    }

    public void setEarnedPoint(Integer earnedPoint) {
        this.earnedPoint = earnedPoint;
    }

    public Integer getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(Integer paidAmount) {
        this.paidAmount = paidAmount;
    }

    public String getPayMethod() {
        return payMethod;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    public Timestamp getPayTime() {
        return payTime;
    }

    public void setPayTime(Timestamp payTime) {
        this.payTime = payTime;
    }

    public String getNewGrade() {
        return newGrade;
    }

    public void setNewGrade(String newGrade) {
        this.newGrade = newGrade;
    }

    public Integer getRemainPoint() {
        return remainPoint;
    }

    public void setRemainPoint(Integer remainPoint) {
        this.remainPoint = remainPoint;
    }
}
