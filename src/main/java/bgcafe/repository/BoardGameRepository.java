package bgcafe.repository;

import bgcafe.domain.BoardGame;
import bgcafe.domain.GameSearch;

import java.util.List;
import java.util.Optional;

public interface BoardGameRepository {
    List<BoardGame> search(GameSearch search);  // 조건에 맞는 게임 목록 (조건이 없으면 전체)
    Optional<BoardGame> findById(int id);
    void save(BoardGame game);
    void update(BoardGame game);
    void delete(int id);                        // 논리 삭제 (삭제여부 = 'T')
    List<String> findGenres(int id);
    void saveGenre(int id, String genre);
    void deleteGenres(int id);
}
