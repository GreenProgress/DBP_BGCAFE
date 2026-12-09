package bgcafe.controller;

import bgcafe.service.CheckoutService;
import bgcafe.service.UsageStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CheckoutController {
    private final CheckoutService checkoutService;
    private final UsageStatusService usageStatusService;

    @Autowired
    public CheckoutController(CheckoutService checkoutService, UsageStatusService usageStatusService) {
        this.checkoutService = checkoutService;
        this.usageStatusService = usageStatusService;
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam("recordId") int recordId,
                           @RequestParam("payMethod") String payMethod,
                           @RequestParam("usedPoint") int usedPoint, Model model) {
        try {
            model.addAttribute("result", checkoutService.checkout(recordId, payMethod, usedPoint));
        } catch (IllegalStateException e) {
            // 정산 실패 : 이용 현황 화면에 오류 메시지를 함께 표시
            model.addAttribute("message", e.getMessage());
            model.addAttribute("usages", usageStatusService.findCurrentUsages());
            return "usages/usageList";
        }
        return "usages/checkoutResult";
    }
}
