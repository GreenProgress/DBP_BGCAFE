package bgcafe.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.sql.Date;

// 회원 테이블. 총방문횟수·누적결제금액·등급·포인트는 트리거가 관리하므로 웹에서 수정하지 않는다.
// updatable = false : JPA가 UPDATE할 때 이 컬럼들을 빼도록 한다.
@Entity
@Table(name = "회원")
public class Member {
    @Id
    @Column(name = "회원번호")
    private Integer id;
    @Column(name = "회원이름")
    private String name;
    @Column(name = "생년월일")
    private Date birthDate;
    @Column(name = "전화번호")
    private String phone;
    @Column(name = "나이")
    private Integer age;
    @Column(name = "가입일자")
    private Date joinDate;
    @Column(name = "총방문횟수", updatable = false)
    private Integer visitCount;
    @Column(name = "누적결제금액", updatable = false)
    private Integer totalPaid;
    @Column(name = "탈퇴여부")
    private String withdrawn;
    @Column(name = "회원등급", updatable = false)
    private String grade;
    @Column(name = "포인트", updatable = false)
    private Integer point;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Date getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(Date joinDate) {
        this.joinDate = joinDate;
    }

    public Integer getVisitCount() {
        return visitCount;
    }

    public void setVisitCount(Integer visitCount) {
        this.visitCount = visitCount;
    }

    public Integer getTotalPaid() {
        return totalPaid;
    }

    public void setTotalPaid(Integer totalPaid) {
        this.totalPaid = totalPaid;
    }

    public String getWithdrawn() {
        return withdrawn;
    }

    public void setWithdrawn(String withdrawn) {
        this.withdrawn = withdrawn;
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
}
