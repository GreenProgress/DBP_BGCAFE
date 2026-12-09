package bgcafe.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// 요금제 테이블
@Entity
@Table(name = "요금제")
public class PricePlan {
    @Id
    @Column(name = "요금제이름")
    private String name;
    @Column(name = "기본금액")
    private Integer basePrice;
    @Column(name = "기본이용시간")
    private Integer baseTime;
    @Column(name = "시간당초과요금")
    private Integer extraPrice;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(Integer basePrice) {
        this.basePrice = basePrice;
    }

    public Integer getBaseTime() {
        return baseTime;
    }

    public void setBaseTime(Integer baseTime) {
        this.baseTime = baseTime;
    }

    public Integer getExtraPrice() {
        return extraPrice;
    }

    public void setExtraPrice(Integer extraPrice) {
        this.extraPrice = extraPrice;
    }
}
