package org.socket.game.eattheland.dto;
import java.util.List;

public class GameState {
    public int width;
    public int height;
    public int[][] tiles; // 각 타일의 소유자 색 인덱스 (-1 = empty)
    public List<PlayerState> players;
}
