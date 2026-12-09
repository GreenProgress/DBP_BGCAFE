package bgcafe.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// 테이블(좌석) 테이블
@Entity
@Table(name = "테이블")
public class CafeTable {
    @Id
    @Column(name = "테이블번호")
    private Integer id;
    @Column(name = "수용인원")
    private Integer capacity;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }
}
