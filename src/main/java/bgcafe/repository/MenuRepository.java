package bgcafe.repository;

import bgcafe.domain.Menu;

import java.util.List;
import java.util.Optional;

public interface MenuRepository {
    List<Menu> findAll();              // 삭제되지 않은 메뉴 목록
    Optional<Menu> findById(int id);
    void save(Menu menu);
    void update(Menu menu);
    void delete(int id);               // 논리 삭제 (삭제여부 = 'T')
}
