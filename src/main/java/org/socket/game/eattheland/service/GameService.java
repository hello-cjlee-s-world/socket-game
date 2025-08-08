package org.socket.game.eattheland.service;
import org.socket.game.eattheland.dto.GameState;
import org.socket.game.eattheland.dto.PlayerAction;
import org.socket.game.eattheland.dto.PlayerState;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GameService {
    private final int width = 40;
    private final int height = 30;
    private final int[][] tiles = new int[height][width];
    private final Map<String, PlayerState> players = new HashMap<>();
    private final Random random = new Random();

    public GameService() {
        for (int r = 0; r < height; r++) Arrays.fill(tiles[r], -1);
    }

    public synchronized PlayerState addPlayer(String id) {
        PlayerState p = new PlayerState();
        p.id = id;
        p.x = random.nextInt(width);
        p.y = random.nextInt(height);
        p.color = Math.abs(id.hashCode()) % 6; // 색 인덱스 제한
        players.put(id, p);
        // 점유 시작
        tiles[p.y][p.x] = p.color;
        return p;
    }

    public synchronized void removePlayer(String id) {
        players.remove(id);
    }

    public synchronized void applyAction(PlayerAction action) {
        PlayerState p = players.get(action.playerId);
        if (p == null) return;
        int nx = Math.max(0, Math.min(width - 1, p.x + action.dx));
        int ny = Math.max(0, Math.min(height - 1, p.y + action.dy));
        p.x = nx; p.y = ny;
        tiles[ny][nx] = p.color; // 칠함
    }

    public synchronized GameState getStateSnapshot() {
        GameState s = new GameState();
        s.width = width; s.height = height;
        s.tiles = new int[height][width];
        for (int r = 0; r < height; r++) System.arraycopy(tiles[r], 0, s.tiles[r], 0, width);
        s.players = new ArrayList<>(players.values());
        return s;
    }
}