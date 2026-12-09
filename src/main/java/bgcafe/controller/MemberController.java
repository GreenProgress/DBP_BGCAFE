package bgcafe.controller;

import bgcafe.domain.Member;
import bgcafe.domain.MemberSearch;
import bgcafe.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MemberController {
    private final MemberService memberService;

    @Autowired
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // 처음 들어오면 조건 없이 전체 목록
    @GetMapping("/members")
    public String list(Model model) {
        MemberSearch search = new MemberSearch();
        model.addAttribute("search", search);
        model.addAttribute("members", memberService.searchMembers(search));
        return "members/memberList";
    }

    // 검색 버튼 : 입력한 조건으로 검색
    @PostMapping("/members")
    public String search(MemberSearch search, Model model) {
        model.addAttribute("search", search);
        model.addAttribute("members", memberService.searchMembers(search));
        return "members/memberList";
    }

    @GetMapping("/members/new")
    public String createForm(Model model) {
        model.addAttribute("member", new Member());
        return "members/createMemberForm";
    }

    @PostMapping("/members/new")
    public String create(Member member, Model model) {
        try {
            memberService.join(member);
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
            model.addAttribute("member", member);   // 입력한 값을 그대로 다시 보여 줌
            return "members/createMemberForm";
        }
        return "redirect:/members";
    }

    @GetMapping("/members/edit")
    public String editForm(@RequestParam("id") int id, Model model) {
        try {
            model.addAttribute("member", memberService.findMember(id));
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
            return "message";
        }
        return "members/editMemberForm";
    }

    @PostMapping("/members/edit")
    public String edit(Member member, Model model) {
        try {
            memberService.updateMember(member);
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
            model.addAttribute("member", member);
            return "members/editMemberForm";
        }
        return "redirect:/members";
    }

    @PostMapping("/members/withdraw")
    public String withdraw(@RequestParam("id") int id) {
        memberService.withdrawMember(id);
        return "redirect:/members";
    }
}
