package bgcafe.service;

import bgcafe.domain.Menu;
import bgcafe.repository.MenuRepository;
import bgcafe.repository.SequenceRepository;
import jakarta.transaction.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.List;

// SpringConfig에서 @Bean으로 등록한다.
@Transactional
public class MenuService {
    private final MenuRepository menuRepository;
    private final SequenceRepository sequenceRepository;

    public MenuService(MenuRepository menuRepository, SequenceRepository sequenceRepository) {
        this.menuRepository = menuRepository;
        this.sequenceRepository = sequenceRepository;
    }

    // 메뉴 목록 조회
    public List<Menu> findMenus() {
        return menuRepository.findAll();
    }

    // 메뉴 한 개 조회 (수정 화면)
    public Menu findMenu(int id) {
        return menuRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("존재하지 않는 메뉴입니다."));
    }

    // 메뉴 등록 : 검증 → 새 번호 발급 → 저장
    public void addMenu(Menu menu) {
        validate(menu);
        menu.setId(sequenceRepository.nextMenuId());
        menu.setDeleted("F");
        menuRepository.save(menu);
    }

    // 메뉴 수정 (재고수량 포함)
    public void updateMenu(Menu menu) {
        validate(menu);
        menuRepository.update(menu);
    }

    // 메뉴 삭제 (논리 삭제)
    public void deleteMenu(int id) {
        menuRepository.delete(id);
    }

    private void validate(Menu menu) {
        if (menu.getName() == null || menu.getName().isBlank()
                || menu.getCategory() == null || menu.getCategory().isBlank()) {
            throw new IllegalStateException("메뉴 이름과 카테고리를 입력하세요.");
        }
        // 한글은 한 글자가 3바이트 (메뉴이름 30바이트, 카테고리 10바이트)
        if (menu.getName().getBytes(StandardCharsets.UTF_8).length > 30) {
            throw new IllegalStateException("메뉴 이름은 한글 10자까지 입력할 수 있습니다.");
        }
        if (menu.getCategory().getBytes(StandardCharsets.UTF_8).length > 10) {
            throw new IllegalStateException("카테고리는 한글 3자까지 입력할 수 있습니다.");
        }
        if (menu.getPrice() == null || menu.getPrice() < 0 || menu.getStock() == null || menu.getStock() < 0) {
            throw new IllegalStateException("가격과 재고수량은 0 이상의 숫자로 입력하세요.");
        }
    }
}
