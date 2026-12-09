package bgcafe.controller;

import bgcafe.service.MemberDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MemberDetailController {
    private final MemberDetailService memberDetailService;

    @Autowired
    public MemberDetailController(MemberDetailService memberDetailService) {
        this.memberDetailService = memberDetailService;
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
}
