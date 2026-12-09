package bgcafe.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.sql.Timestamp;

// 청구서 테이블
@Entity
@Table(name = "청구서")
public class Invoice {
    @Id
    @Column(name = "청구번호")
    private Integer id;
    @Column(name = "결제수단")
    private String payMethod;
    @Column(name = "결제시각")
    private Timestamp payTime;
    @Column(name = "최종요금")
    private Integer totalFee;
    @Column(name = "사용포인트")
    private Integer usedPoint;
    @Column(name = "적립포인트")
    private Integer earnedPoint;
    @Column(name = "최종결제금액")
    private Integer paidAmount;
    @Column(name = "결제상태")
    private String payStatus;
    @Column(name = "기록번호")
    private Integer recordId;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Integer getRecordId() {
        return recordId;
    }

    public void setRecordId(Integer recordId) {
        this.recordId = recordId;
    }
}
