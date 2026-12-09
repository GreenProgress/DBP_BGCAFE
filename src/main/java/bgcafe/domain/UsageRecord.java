package bgcafe.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.sql.Date;
import java.sql.Timestamp;

// 이용기록 테이블
@Entity
@Table(name = "이용기록")
public class UsageRecord {
    @Id
    @Column(name = "기록번호")
    private Integer id;
    @Column(name = "이용날짜")
    private Date useDate;
    @Column(name = "이용시작시각")
    private Timestamp startTime;
    @Column(name = "이용종료시각")
    private Timestamp endTime;
    @Column(name = "이용시간")
    private Integer minutes;
    @Column(name = "회원번호")
    private Integer memberId;
    @Column(name = "테이블번호")
    private Integer tableNo;
    @Column(name = "요금제이름")
    private String planName;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Integer getMemberId() {
        return memberId;
    }

    public void setMemberId(Integer memberId) {
        this.memberId = memberId;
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
}
