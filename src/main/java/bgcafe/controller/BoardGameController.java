package bgcafe.controller;

import bgcafe.domain.BoardGame;
import bgcafe.domain.GameSearch;
import bgcafe.service.BoardGameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BoardGameController {
    private final BoardGameService boardGameService;

    @Autowired
    public BoardGameController(BoardGameService boardGameService) {
        this.boardGameService = boardGameService;
    }

    // 처음 들어오면 조건 없이 전체 목록
    @GetMapping("/games")
    public String list(Model model) {
        return search(new GameSearch(), model);
    }

    // 검색 버튼 : 입력한 조건으로 검색
    @PostMapping("/games")
    public String search(GameSearch search, Model model) {
        model.addAttribute("search", search);
        model.addAttribute("allGenres", BoardGame.GENRES);
        model.addAttribute("games", boardGameService.searchGames(search));
        return "games/gameList";
    }

    @GetMapping("/games/new")
    public String createForm(Model model) {
        model.addAttribute("game", new BoardGame());
        model.addAttribute("allGenres", BoardGame.GENRES);
        return "games/createGameForm";
    }

    @PostMapping("/games/new")
    public String create(BoardGame game, Model model) {
        try {
            boardGameService.addGame(game);
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
            model.addAttribute("game", game);   // 입력한 값을 그대로 다시 보여 줌
            model.addAttribute("allGenres", BoardGame.GENRES);
            return "games/createGameForm";
        }
        return "redirect:/games";
    }

    @GetMapping("/games/edit")
    public String editForm(@RequestParam("id") int id, Model model) {
        try {
            model.addAttribute("game", boardGameService.findGame(id));
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
            return "message";
        }
        model.addAttribute("allGenres", BoardGame.GENRES);
        return "games/editGameForm";
    }

    @PostMapping("/games/edit")
    public String edit(BoardGame game, Model model) {
        try {
            boardGameService.updateGame(game);
        } catch (IllegalStateException e) {
            model.addAttribute("message", e.getMessage());
            model.addAttribute("game", game);
            model.addAttribute("allGenres", BoardGame.GENRES);
            return "games/editGameForm";
        }
        return "redirect:/games";
    }

    @PostMapping("/games/delete")
    public String delete(@RequestParam("id") int id) {
        boardGameService.deleteGame(id);
        return "redirect:/games";
    }
}
