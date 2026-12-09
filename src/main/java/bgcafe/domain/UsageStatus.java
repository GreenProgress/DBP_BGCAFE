package bgcafe.domain;

import java.sql.Date;
import java.sql.Timestamp;

// 현재 이용 현황 한 줄 (이용기록 + 회원 + 테이블 + 요금제)
public class UsageStatus {
    private Integer recordId;   // 기록번호
    private Integer memberId;   // 회원번호
    private String memberName;   // 회원이름
    private String grade;   // 회원등급
    private Integer point;   // 포인트
    private Integer tableNo;   // 테이블번호
    private Integer capacity;   // 수용인원
    private String planName;   // 요금제이름
    private Integer basePrice;   // 기본금액
    private Date useDate;   // 이용날짜
    private Timestamp startTime;   // 이용시작시각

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

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public Integer getPoint() {
        return point;
    }

    public void setPoint(Integer point) {
        this.point = point;
    }

    public Integer getTableNo() {
        return tableNo;
    }

    public void setTableNo(Integer tableNo) {
        this.tableNo = tableNo;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public Integer getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(Integer basePrice) {
        this.basePrice = basePrice;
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
}
