package bgcafe.controller;

import bgcafe.domain.Menu;
import bgcafe.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MenuController {
    private final MenuService menuService;

    @Autowired
    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/menus")
    public String list(Model model) {
        model.addAttribute("menus", menuService.findMenus());
        return "menus/menuList";
    }

    @GetMapping("/menus/new")
    public String createForm(Model model) {
        model.addAttribute("menu", new Menu());
        return "menus/createMenuForm";
    }

    @PostMapping("/menus/new")
    public String create(Menu menu, Model model) {
        try {
            menuService.addMenu(menu);
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
            model.addAttribute("menu", menu);   // 입력한 값을 그대로 다시 보여 줌
            return "menus/createMenuForm";
        }
        return "redirect:/menus";
    }

    @GetMapping("/menus/edit")
    public String editForm(@RequestParam("id") int id, Model model) {
        try {
            model.addAttribute("menu", menuService.findMenu(id));
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
            return "message";
        }
        return "menus/editMenuForm";
    }

    @PostMapping("/menus/edit")
    public String edit(Menu menu, Model model) {
        try {
            menuService.updateMenu(menu);
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
            model.addAttribute("menu", menu);
            return "menus/editMenuForm";
        }
        return "redirect:/menus";
    }

    @PostMapping("/menus/delete")
    public String delete(@RequestParam("id") int id) {
        menuService.deleteMenu(id);
        return "redirect:/menus";
    }
}
