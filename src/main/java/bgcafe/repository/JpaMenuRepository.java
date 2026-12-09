package bgcafe.repository;

import bgcafe.domain.Menu;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

public class JpaMenuRepository implements MenuRepository {
    private final EntityManager em;

    public JpaMenuRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<Menu> findAll() {
        return em.createQuery("select m from Menu m where m.deleted = 'F' order by m.id", Menu.class)
                .getResultList();
    }

    @Override
    public Optional<Menu> findById(int id) {
        Menu menu = em.find(Menu.class, id);
        return Optional.ofNullable(menu);
    }

    @Override
    public void save(Menu menu) {
        em.persist(menu);
    }

    // find로 꺼낸 객체의 값을 바꾸면 트랜잭션이 끝날 때 JPA가 UPDATE를 실행한다.
    @Override
    public void update(Menu menu) {
        Menu found = em.find(Menu.class, menu.getId());
        if (found != null) {
            found.setName(menu.getName());
            found.setCategory(menu.getCategory());
            found.setPrice(menu.getPrice());
            found.setStock(menu.getStock());
        }
    }

    @Override
    public void delete(int id) {
        Menu found = em.find(Menu.class, id);
        if (found != null) {
            found.setDeleted("T");
        }
    }
}
