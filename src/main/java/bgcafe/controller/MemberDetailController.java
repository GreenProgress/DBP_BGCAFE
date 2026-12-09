package bgcafe.controller;

import bgcafe.service.MemberDetailService;
import bgcafe.service.RefundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MemberDetailController {
    private final MemberDetailService memberDetailService;
    private final RefundService refundService;

    @Autowired
    public MemberDetailController(MemberDetailService memberDetailService, RefundService refundService) {
        this.memberDetailService = memberDetailService;
        this.refundService = refundService;
    }

    @GetMapping("/members/detail")
    public String detail(@RequestParam("id") int id, Model model) {
        try {
            model.addAttribute("detail", memberDetailService.findMemberDetail(id));
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
            return "message";
        }
        return "members/memberDetail";
    }

    @PostMapping("/members/refund")
    public String refund(@RequestParam("invoiceId") int invoiceId,
                         @RequestParam("memberId") int memberId, Model model) {
        try {
            refundService.refund(invoiceId);
        } catch (IllegalStateException e) {
            // 환불 실패 : 회원 상세 화면에 오류 메시지를 함께 표시
            model.addAttribute("message", e.getMessage());
            return detail(memberId, model);
        }
        return "redirect:/members/detail?id=" + memberId;
    }
}
