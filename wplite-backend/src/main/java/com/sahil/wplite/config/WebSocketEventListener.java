package com.sahil.wplite.config;

import com.sahil.wplite.dto.PresenceMessage;
import com.sahil.wplite.service.OnlineUserService;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class WebSocketEventListener {
    private final OnlineUserService
            onlineUserService;
    private final SimpMessagingTemplate 
            messagingTemplate;
    private final Map<String, Long>
            sessionUsers =
            new ConcurrentHashMap<>();
    public WebSocketEventListener(
            OnlineUserService onlineUserService,
            SimpMessagingTemplate messagingTemplate
    ) {
        this.onlineUserService =
                onlineUserService;
        this.messagingTemplate =
                messagingTemplate;
    }
    @EventListener
    public void handleConnect(
            SessionConnectEvent event
    ) {
        StompHeaderAccessor accessor =
                StompHeaderAccessor.wrap(
                        event.getMessage()
                );
        String userId =
                accessor.getFirstNativeHeader(
                        "userId"
                );
        if (userId != null) {
            Long id =
                    Long.parseLong(userId);
            onlineUserService
                    .userConnected(id);
            sessionUsers.put(
                    accessor.getSessionId(),
                    id
            );
            messagingTemplate
                    .convertAndSend(
                            "/topic/presence",
                            new PresenceMessage(
                                    id,
                                    true
                            )
                    );
        }
}
        @EventListener
        public void handleDisconnect(
                SessionDisconnectEvent event
        ) {
            Long userId =
                    sessionUsers.remove(
                            event.getSessionId()
                    );
            if (userId != null) {
                onlineUserService
                        .userDisconnected(
                                userId
                        );
                messagingTemplate
                        .convertAndSend(
                                "/topic/presence",
                                new PresenceMessage(
                                        userId,
                                        false
                                )
                        );
            }
        }
}