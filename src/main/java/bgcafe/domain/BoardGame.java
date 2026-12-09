package bgcafe.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// 보드게임과 그 게임의 장르 (장르는 보드게임장르 테이블에서 가져온다)
public class BoardGame {
    // 보드게임장르 테이블의 CHECK 제약조건에 있는 장르 20종
    public static final List<String> GENRES = Arrays.asList(
            "전략", "가족", "파티", "협력", "추상전략", "경제", "덱빌딩", "엔진빌딩", "지역장악", "타일배치",
            "주사위", "자원관리", "협상", "추리", "사회적추론", "워게임", "테마", "SF", "판타지", "탐험");

    private Integer id;   // 등록번호
    private String name;   // 게임이름
    private Integer minPlayers;   // 최소적정인원
    private Integer maxPlayers;   // 최대적정인원
    private String maker;   // 제작사
    private String deleted;   // 삭제여부
    private List<String> genres = new ArrayList<>();   // 등록·수정 화면에서 선택한 장르
    private String genreText;   // 목록에 표시할 장르 (예: 가족, 전략)
    private String rented;   // 대여중이면 'T'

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

    public Integer getMinPlayers() {
        return minPlayers;
    }

    public void setMinPlayers(Integer minPlayers) {
        this.minPlayers = minPlayers;
    }

    public Integer getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(Integer maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    public String getMaker() {
        return maker;
    }

    public void setMaker(String maker) {
        this.maker = maker;
    }

    public String getDeleted() {
        return deleted;
    }

    public void setDeleted(String deleted) {
        this.deleted = deleted;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public String getGenreText() {
        return genreText;
    }

    public void setGenreText(String genreText) {
        this.genreText = genreText;
    }

    public String getRented() {
        return rented;
    }

    public void setRented(String rented) {
        this.rented = rented;
    }
}
