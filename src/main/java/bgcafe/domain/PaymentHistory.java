package bgcafe.domain;

import java.sql.Date;
import java.sql.Timestamp;

// 회원 상세의 이용·결제내역 한 줄 (이용기록과 청구서를 조인한 결과)
public class PaymentHistory {
    private Integer recordId;   // 기록번호
    private Date useDate;   // 이용날짜
    private Timestamp startTime;   // 이용시작시각
    private Timestamp endTime;   // 이용종료시각
    private Integer minutes;   // 이용시간(분)
    private Integer tableNo;   // 테이블번호
    private String planName;   // 요금제이름
    private Integer invoiceId;   // 청구번호
    private String payMethod;   // 결제수단
    private Timestamp payTime;   // 결제시각
    private Integer totalFee;   // 최종요금
    private Integer usedPoint;   // 사용포인트
    private Integer earnedPoint;   // 적립포인트
    private Integer paidAmount;   // 최종결제금액
    private String payStatus;   // 결제상태

    public Integer getRecordId() {
        return recordId;
    }

    public void setRecordId(Integer recordId) {
        this.recordId = recordId;
    }

    public Date getUseDate() {
        return useDate;
    }

    public void setUseDate(Date useDate) {
        this.useDate = useDate;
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

    public Integer getTableNo() {
        return tableNo;
    }

    public void setTableNo(Integer tableNo) {
        this.tableNo = tableNo;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public Integer getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Integer invoiceId) {
        this.invoiceId = invoiceId;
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

    public String getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(String payStatus) {
        this.payStatus = payStatus;
    }
}
