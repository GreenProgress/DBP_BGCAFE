package bgcafe.domain;

import java.util.List;

// 회원 상세 화면에 보여 줄 내용 묶음
public class MemberDetail {
    private Member member;   // 회원정보
    private List<PaymentHistory> payments;   // 이용·결제내역
    private List<GradeHistory> gradeHistories;   // 등급변경이력

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public List<PaymentHistory> getPayments() {
        return payments;
    }

    public void setPayments(List<PaymentHistory> payments) {
        this.payments = payments;
    }

    public List<GradeHistory> getGradeHistories() {
        return gradeHistories;
    }

    public void setGradeHistories(List<GradeHistory> gradeHistories) {
        this.gradeHistories = gradeHistories;
    }
}
