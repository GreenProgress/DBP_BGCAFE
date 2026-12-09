package bgcafe.repository;

import bgcafe.domain.Member;
import bgcafe.domain.MemberSearch;

import java.util.List;
import java.util.Optional;

public interface MemberRepository {
    List<Member> search(MemberSearch search);   // 입력된 조건만 사용하는 동적 검색
    Optional<Member> findById(int id);
    void save(Member member);
    void update(Member member);                 // 이름, 생년월일, 전화번호, 나이만 수정
    void withdraw(int id);                      // 논리 삭제 (탈퇴여부 = 'T')
}
