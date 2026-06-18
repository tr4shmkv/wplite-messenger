package com.sahil.wplite.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.sahil.wplite.dto.ChatMessage;
import com.sahil.wplite.dto.MessageRequest;
import com.sahil.wplite.dto.MessageResponse;
import com.sahil.wplite.service.MessageService;

@Controller
public class ChatWebSocketController {
    private final SimpMessagingTemplate
            messagingTemplate;
    private final MessageService
            messageService;
    public ChatWebSocketController(
            SimpMessagingTemplate
                    messagingTemplate,
            MessageService
                    messageService
    ) {
        this.messagingTemplate =
                messagingTemplate;
        this.messageService =
                messageService;
    }
    @MessageMapping("/chat")
    public void sendMessage(
            ChatMessage chatMessage
    ) {
            System.out.println(
                "Received websocket message: " +
                chatMessage.getContent()
        );
        MessageRequest request =
                new MessageRequest();
        request.setSenderId(
                chatMessage.getSenderId()
        );
        request.setReceiverId(
                chatMessage.getReceiverId()
        );
        request.setContent(
                chatMessage.getContent()
        );
        request.setMediaUrl(
                chatMessage.getMediaUrl()
        );
        request.setFileName(
                chatMessage.getFileName()
        );
        request.setType(
                chatMessage.getType()
        );
        MessageResponse savedMessage =
                messageService
                        .sendMessage(
                                request
                        );
        messagingTemplate
                .convertAndSend(
                        "/topic/messages/" +
                        chatMessage.getReceiverId(),
                        savedMessage
                );
        messagingTemplate
                .convertAndSend(
                "/topic/messages/" +
                chatMessage.getSenderId(),
                savedMessage
                );
    }
}