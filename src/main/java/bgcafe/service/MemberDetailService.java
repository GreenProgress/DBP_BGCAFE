package bgcafe.service;

import bgcafe.domain.Member;
import bgcafe.domain.MemberDetail;
import bgcafe.repository.MemberDetailRepository;
import bgcafe.repository.MemberRepository;
import jakarta.transaction.Transactional;

// SpringConfig에서 @Bean으로 등록한다.
@Transactional
public class MemberDetailService {
    private final MemberRepository memberRepository;
    private final MemberDetailRepository memberDetailRepository;

    public MemberDetailService(MemberRepository memberRepository, MemberDetailRepository memberDetailRepository) {
        this.memberRepository = memberRepository;
        this.memberDetailRepository = memberDetailRepository;
    }

    // 회원 상세 : 회원정보 + 이용·결제내역 + 등급변경이력
    public MemberDetail findMemberDetail(int memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalStateException("존재하지 않는 회원입니다."));
        MemberDetail detail = new MemberDetail();
        detail.setMember(member);
        detail.setPayments(memberDetailRepository.findPayments(memberId));
        detail.setGradeHistories(memberDetailRepository.findGradeHistories(memberId));
        return detail;
    }
}
