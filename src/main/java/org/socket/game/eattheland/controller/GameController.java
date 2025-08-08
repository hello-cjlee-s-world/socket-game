package org.socket.game.eattheland.controller;


import org.socket.game.eattheland.dto.GameState;
import org.socket.game.eattheland.dto.PlayerAction;
import org.socket.game.eattheland.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.util.UUID;

@Controller
public class GameController {

    @Autowired
    private GameService gameService;

    @Autowired
    private SimpMessagingTemplate template;

    // 클라이언트가 /app/join 로 요청하면 플레이어를 추가하고 전체 상태 전송
    @MessageMapping("/join")
    public void join(Principal principal) {
        // Principal이 null일 수 있으므로 임의 id 생성
        String id = UUID.randomUUID().toString();
        gameService.addPlayer(id);
        GameState s = gameService.getStateSnapshot();
        template.convertAndSend("/topic/state", s);
    }

    @MessageMapping("/move")
    public void move(PlayerAction action) {
        gameService.applyAction(action);
        GameState s = gameService.getStateSnapshot();
        template.convertAndSend("/topic/state", s);
    }
}