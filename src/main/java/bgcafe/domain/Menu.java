package bgcafe.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// 메뉴 테이블
@Entity
@Table(name = "메뉴")
public class Menu {
    @Id
    @Column(name = "메뉴번호")
    private Integer id;
    @Column(name = "메뉴이름")
    private String name;
    @Column(name = "카테고리")
    private String category;
    @Column(name = "메뉴가격")
    private Integer price;
    @Column(name = "재고수량")
    private Integer stock;
    @Column(name = "삭제여부")
    private String deleted;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getDeleted() {
        return deleted;
    }

    public void setDeleted(String deleted) {
        this.deleted = deleted;
    }
}
