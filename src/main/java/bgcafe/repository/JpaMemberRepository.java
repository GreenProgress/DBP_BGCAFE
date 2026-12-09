package bgcafe.repository;

import bgcafe.domain.Member;
import bgcafe.domain.MemberSearch;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

import java.util.List;
import java.util.Optional;

public class JpaMemberRepository implements MemberRepository {
    private final EntityManager em;

    public JpaMemberRepository(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<Member> search(MemberSearch search) {
        boolean hasName = search.getName() != null && !search.getName().isEmpty();
        boolean hasPhone = search.getPhone() != null && !search.getPhone().isEmpty();
        boolean hasGrade = search.getGrade() != null && !search.getGrade().isEmpty();
        boolean hasWithdrawn = search.getWithdrawn() != null && !search.getWithdrawn().isEmpty();

        // 입력된 조건만 where 절에 붙이는 동적 JPQL
        String jpql = "select m from Member m where 1 = 1";
        if (hasName) jpql += " and m.name like :name";
        if (hasPhone) jpql += " and m.phone like :phone";
        if (hasGrade) jpql += " and m.grade = :grade";
        if (hasWithdrawn) jpql += " and m.withdrawn = :withdrawn";
        jpql += " order by m.id";

        Query query = em.createQuery(jpql, Member.class);
        if (hasName) query.setParameter("name", "%" + search.getName() + "%");
        if (hasPhone) query.setParameter("phone", "%" + search.getPhone() + "%");
        if (hasGrade) query.setParameter("grade", search.getGrade());
        if (hasWithdrawn) query.setParameter("withdrawn", search.getWithdrawn());
        return query.getResultList();
    }

    @Override
    public Optional<Member> findById(int id) {
        Member member = em.find(Member.class, id);
        return Optional.ofNullable(member);
    }

    @Override
    public void save(Member member) {
        em.persist(member);
    }

    // find로 꺼낸 객체의 값을 바꾸면 트랜잭션이 끝날 때 JPA가 UPDATE를 실행한다.
    @Override
    public void update(Member member) {
        Member found = em.find(Member.class, member.getId());
        if (found != null) {
            found.setName(member.getName());
            found.setBirthDate(member.getBirthDate());
            found.setPhone(member.getPhone());
            found.setAge(member.getAge());
        }
    }

    @Override
    public void withdraw(int id) {
        Member found = em.find(Member.class, id);
        if (found != null) {
            found.setWithdrawn("T");
        }
    }
}
