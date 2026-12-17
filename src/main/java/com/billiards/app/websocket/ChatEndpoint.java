package com.billiards.app.websocket;

import jakarta.websocket.*;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@ServerEndpoint("/ws/chat/{userId}")
@Component
public class ChatEndpoint {

    // 存放所有在线用户的 session
    private static final Map<String, Session> onlineUsers = new ConcurrentHashMap<>();

    @OnOpen
    public void onOpen(Session session, @PathParam("userId") String userId) {
        onlineUsers.put(userId, session);
        System.out.println("用户上线了: " + userId);
    }

    @OnMessage
    public void onMessage(String message, Session session, @PathParam("userId") String userId) {
        // message 的格式我们可以定为 "目标用户ID|消息内容"，例如 "2|你好啊"
        String[] parts = message.split("\\|", 2);
        if (parts.length == 2) {
            String toUserId = parts[0];
            String text = parts[1];

            // 查找对方是否在线，在线就立刻发过去！这就是实时通讯！
            Session toSession = onlineUsers.get(toUserId);
            if (toSession != null && toSession.isOpen()) {
                toSession.getAsyncRemote().sendText(userId + "|" + text);
            }
        }
    }

    @OnClose
    public void onClose(Session session, @PathParam("userId") String userId) {
        onlineUsers.remove(userId);
        System.out.println("用户下线了: " + userId);
    }
}