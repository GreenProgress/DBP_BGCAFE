package bgcafe.domain;

import java.util.ArrayList;
import java.util.List;

// 보드게임 검색 조건 (입력하지 않은 조건은 null 또는 빈 값)
public class GameSearch {
    private Integer players;   // 인원수
    private List<String> genres = new ArrayList<>();   // 선택한 장르들
    private String name;   // 게임이름
    private String maker;   // 제작사
    private String available;   // 'T'면 대여 가능한 게임만

    public Integer getPlayers() {
        return players;
    }

    public void setPlayers(Integer players) {
        this.players = players;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMaker() {
        return maker;
    }

    public void setMaker(String maker) {
        this.maker = maker;
    }

    public String getAvailable() {
        return available;
    }

    public void setAvailable(String available) {
        this.available = available;
    }
}
