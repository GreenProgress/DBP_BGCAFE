package bgcafe.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.sql.Timestamp;

// 등급변경이력 테이블 (T_회원_등급산정 트리거가 INSERT)
@Entity
@Table(name = "등급변경이력")
public class GradeHistory {
    @Id
    @Column(name = "이력번호")
    private Integer id;
    @Column(name = "회원번호")
    private Integer memberId;
    @Column(name = "이전등급")
    private String oldGrade;
    @Column(name = "변경등급")
    private String newGrade;
    @Column(name = "변경일시")
    private Timestamp changedAt;
    @Column(name = "변경사유")
    private String reason;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getMemberId() {
        return memberId;
    }

    public void setMemberId(Integer memberId) {
        this.memberId = memberId;
    }

    public String getOldGrade() {
        return oldGrade;
    }

    public void setOldGrade(String oldGrade) {
        this.oldGrade = oldGrade;
    }

    public String getNewGrade() {
        return newGrade;
    }

    public void setNewGrade(String newGrade) {
        this.newGrade = newGrade;
    }

    public Timestamp getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(Timestamp changedAt) {
        this.changedAt = changedAt;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
