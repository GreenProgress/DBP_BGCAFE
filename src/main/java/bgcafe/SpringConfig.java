package bgcafe;

import bgcafe.repository.*;
import bgcafe.service.*;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

// 각 Repository는 return 문의 주석을 바꿔서 작동 방식 변경이 가능하다.
@Configuration
public class SpringConfig {
    private final DataSource dataSource;
    private final EntityManager em;

    @Autowired
    public SpringConfig(DataSource dataSource, EntityManager em) {
        this.dataSource = dataSource;
        this.em = em;
    }

    // ===== 공통 : 시퀀스로 새 번호 발급 =====
    @Bean
    public SequenceRepository sequenceRepository() {
        return new JdbcSequenceRepository(dataSource);
//        return new JdbcTemplateSequenceRepository(dataSource);
    }

    // ===== 메뉴 관리 =====
    @Bean
    public MenuService menuService() {
        return new MenuService(menuRepository(), sequenceRepository());
    }

    @Bean
    public MenuRepository menuRepository() {
        return new JdbcMenuRepository(dataSource);
//        return new JdbcTemplateMenuRepository(dataSource);
//        return new JpaMenuRepository(em);
    }

    // ===== 회원 관리 =====
    @Bean
    public MemberService memberService() {
        return new MemberService(memberRepository(), sequenceRepository());
    }

    @Bean
    public MemberRepository memberRepository() {
        return new JdbcMemberRepository(dataSource);
//        return new JdbcTemplateMemberRepository(dataSource);
//        return new JpaMemberRepository(em);
    }

    // ===== 회원 상세 =====
    @Bean
    public MemberDetailService memberDetailService() {
        return new MemberDetailService(memberRepository(), memberDetailRepository());
    }

    @Bean
    public MemberDetailRepository memberDetailRepository() {
        return new JdbcMemberDetailRepository(dataSource);
//        return new JdbcTemplateMemberDetailRepository(dataSource);
//        return new JpaMemberDetailRepository(em);
    }

    // ===== 현재 이용 현황 =====
    @Bean
    public UsageStatusService usageStatusService() {
        return new UsageStatusService(usageStatusRepository());
    }

    @Bean
    public UsageStatusRepository usageStatusRepository() {
        return new JdbcUsageStatusRepository(dataSource);
//        return new JdbcTemplateUsageStatusRepository(dataSource);
//        return new JpaUsageStatusRepository(em);
    }

    // ===== 퇴장/정산 =====
    @Bean
    public CheckoutService checkoutService() {
        return new CheckoutService(checkoutRepository());
    }

    @Bean
    public CheckoutRepository checkoutRepository() {
        return new JdbcCheckoutRepository(dataSource);
    }

    // ===== 환불 =====
    @Bean
    public RefundService refundService() {
        return new RefundService(refundRepository());
    }

    @Bean
    public RefundRepository refundRepository() {
        return new JdbcRefundRepository(dataSource);
//        return new JdbcTemplateRefundRepository(dataSource);
    }

    // ===== 보드게임 관리 =====
    @Bean
    public BoardGameService boardGameService() {
        return new BoardGameService(boardGameRepository(), sequenceRepository());
    }

    @Bean
    public BoardGameRepository boardGameRepository() {
        return new JdbcBoardGameRepository(dataSource);
//        return new JdbcTemplateBoardGameRepository(dataSource);
    }

    // ===== 매출 조회 =====
    @Bean
    public SalesService salesService() {
        return new SalesService(salesRepository());
    }

    @Bean
    public SalesRepository salesRepository() {
        return new JdbcSalesRepository(dataSource);
//        return new JdbcTemplateSalesRepository(dataSource);
    }
}
