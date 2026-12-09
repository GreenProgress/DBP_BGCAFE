package bgcafe.domain;

// 회원 검색 조건. 입력하지 않은 항목은 null 또는 빈 문자열
public class MemberSearch {
    private String name;
    private String phone;
    private String grade;
    private String withdrawn;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getWithdrawn() {
        return withdrawn;
    }

    public void setWithdrawn(String withdrawn) {
        this.withdrawn = withdrawn;
    }
}
