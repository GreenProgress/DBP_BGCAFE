package bgcafe.service;

import bgcafe.domain.BoardGame;
import bgcafe.domain.GameSearch;
import bgcafe.repository.BoardGameRepository;
import bgcafe.repository.SequenceRepository;
import jakarta.transaction.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.List;

// SpringConfig에서 @Bean으로 등록한다.
// 보드게임과 장르는 테이블이 달라서 SQL이 여러 번 실행된다. 중간에 실패하면 @Transactional이 전부 취소한다.
@Transactional
public class BoardGameService {
    private final BoardGameRepository boardGameRepository;
    private final SequenceRepository sequenceRepository;

    public BoardGameService(BoardGameRepository boardGameRepository, SequenceRepository sequenceRepository) {
        this.boardGameRepository = boardGameRepository;
        this.sequenceRepository = sequenceRepository;
    }

    // 보드게임 검색 (조건이 없으면 전체 목록)
    public List<BoardGame> searchGames(GameSearch search) {
        return boardGameRepository.search(search);
    }

    // 보드게임 한 개와 장르 조회 (수정 화면)
    public BoardGame findGame(int id) {
        BoardGame game = boardGameRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("존재하지 않는 보드게임입니다."));
        game.setGenres(boardGameRepository.findGenres(id));
        return game;
    }

    // 보드게임 등록 : 검증 → 새 번호 발급 → 보드게임 저장 → 장르 저장
    public void addGame(BoardGame game) {
        validate(game);
        game.setId(sequenceRepository.nextGameId());
        game.setDeleted("F");
        boardGameRepository.save(game);
        saveGenres(game);
    }

    // 보드게임 수정 : 검증 → 보드게임 수정 → 기존 장르 삭제 → 선택한 장르 다시 저장
    public void updateGame(BoardGame game) {
        validate(game);
        boardGameRepository.update(game);
        boardGameRepository.deleteGenres(game.getId());
        saveGenres(game);
    }

    // 보드게임 삭제 (논리 삭제)
    public void deleteGame(int id) {
        boardGameRepository.delete(id);
    }

    private void saveGenres(BoardGame game) {
        for (String genre : game.getGenres()) {
            boardGameRepository.saveGenre(game.getId(), genre);
        }
    }

    private void validate(BoardGame game) {
        if (game.getName() == null || game.getName().isBlank()
                || game.getMaker() == null || game.getMaker().isBlank()) {
            throw new IllegalStateException("게임 이름과 제작사를 입력하세요.");
        }
        // 한글은 한 글자가 3바이트 (게임이름 40바이트, 제작사 30바이트)
        if (game.getName().getBytes(StandardCharsets.UTF_8).length > 40) {
            throw new IllegalStateException("게임 이름은 한글 13자까지 입력할 수 있습니다.");
        }
        if (game.getMaker().getBytes(StandardCharsets.UTF_8).length > 30) {
            throw new IllegalStateException("제작사는 한글 10자까지 입력할 수 있습니다.");
        }
        if (game.getMinPlayers() == null || game.getMaxPlayers() == null
                || game.getMinPlayers() < 1 || game.getMinPlayers() > game.getMaxPlayers()) {
            throw new IllegalStateException("인원은 1명 이상이고, 최소 인원이 최대 인원보다 클 수 없습니다.");
        }
    }
}
