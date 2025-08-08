package org.socket.game.eattheland.dto;
public class PlayerAction {
    public String playerId; // 클라이언트가 할당한 id (세션 연결 시 생성해도 됨)
    public int dx; // -1,0,1
    public int dy; // -1,0,1
}