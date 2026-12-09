package bgcafe.repository;

// 시퀀스에서 새 번호를 가져온다.
public interface SequenceRepository {
    int nextMemberId();
    int nextMenuId();
    int nextGameId();
}
