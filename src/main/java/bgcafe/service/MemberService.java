package bgcafe.service;

import bgcafe.domain.Member;
import bgcafe.domain.MemberSearch;
import bgcafe.repository.MemberRepository;
import bgcafe.repository.SequenceRepository;
import jakarta.transaction.Transactional;

import java.nio.charset.StandardCharsets;
import java.sql.Date;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

// SpringConfig에서 @Bean으로 등록한다.
@Transactional
public class MemberService {
    private final MemberRepository memberRepository;
    private final SequenceRepository sequenceRepository;

    public MemberService(MemberRepository memberRepository, SequenceRepository sequenceRepository) {
        this.memberRepository = memberRepository;
        this.sequenceRepository = sequenceRepository;
    }

    // 회원 검색 (조건이 없으면 전체 목록)
    public List<Member> searchMembers(MemberSearch search) {
        return memberRepository.search(search);
    }

    // 회원 한 명 조회 (수정 화면)
    public Member findMember(int id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("존재하지 않는 회원입니다."));
    }

    // 회원 등록 : 검증 → 새 번호 발급 → 초기값 설정 → 저장
    public void join(Member member) {
        validate(member);
        member.setId(sequenceRepository.nextMemberId());
        member.setAge(calculateAge(member.getBirthDate()));
        member.setJoinDate(Date.valueOf(LocalDate.now()));
        member.setVisitCount(0);
        member.setTotalPaid(0);
        member.setWithdrawn("F");
        member.setGrade("일반");
        member.setPoint(0);
        memberRepository.save(member);
    }

    // 회원 수정 : 이름, 생년월일, 전화번호 (나이는 다시 계산)
    public void updateMember(Member member) {
        validate(member);
        member.setAge(calculateAge(member.getBirthDate()));
        memberRepository.update(member);
    }

    // 회원 탈퇴 (논리 삭제)
    public void withdrawMember(int id) {
        memberRepository.withdraw(id);
    }

    private int calculateAge(Date birthDate) {
        return Period.between(birthDate.toLocalDate(), LocalDate.now()).getYears();
    }

    private void validate(Member member) {
        if (member.getName() == null || member.getName().isBlank()
                || member.getPhone() == null || member.getPhone().isBlank()) {
            throw new IllegalStateException("이름과 전화번호를 입력하세요.");
        }
        // 한글은 한 글자가 3바이트 (회원이름 10바이트, 전화번호 20바이트)
        if (member.getName().getBytes(StandardCharsets.UTF_8).length > 10) {
            throw new IllegalStateException("이름은 한글 3자(영문 10자)까지 입력할 수 있습니다.");
        }
        if (member.getPhone().getBytes(StandardCharsets.UTF_8).length > 20) {
            throw new IllegalStateException("전화번호는 20자까지 입력할 수 있습니다.");
        }
        if (member.getBirthDate() == null || member.getBirthDate().toLocalDate().isAfter(LocalDate.now())) {
            throw new IllegalStateException("생년월일을 올바르게 입력하세요.");
        }
    }
}
