package bgcafe.controller;

import bgcafe.domain.SalesSearch;
import bgcafe.service.SalesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SalesController {
    private final SalesService salesService;

    @Autowired
    public SalesController(SalesService salesService) {
        this.salesService = salesService;
    }

    // 처음 들어오면 전체 기간의 월별 매출
    @GetMapping("/sales")
    public String salesForm(Model model) {
        return search(new SalesSearch(), model);
    }

    // 조회 버튼 : 입력한 조건으로 집계
    @PostMapping("/sales")
    public String search(SalesSearch search, Model model) {
        model.addAttribute("search", search);
        try {
            model.addAttribute("rows", salesService.findSales(search));
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
        }
        return "sales/salesList";
    }
}
