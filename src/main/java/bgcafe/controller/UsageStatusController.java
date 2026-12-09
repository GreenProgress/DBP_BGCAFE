package bgcafe.controller;

import bgcafe.service.UsageStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UsageStatusController {
    private final UsageStatusService usageStatusService;

    @Autowired
    public UsageStatusController(UsageStatusService usageStatusService) {
        this.usageStatusService = usageStatusService;
    }

    @GetMapping("/usages")
    public String list(Model model) {
        model.addAttribute("usages", usageStatusService.findCurrentUsages());
        return "usages/usageList";
    }
}
