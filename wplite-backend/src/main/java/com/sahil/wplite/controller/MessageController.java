package com.sahil.wplite.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sahil.wplite.dto.MessageRequest;
import com.sahil.wplite.dto.MessageResponse;
import com.sahil.wplite.service.MessageService;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin
public class MessageController {
    private final MessageService messageService;
    public MessageController(
            MessageService messageService
    ) {
        this.messageService = messageService;
    }
    @PostMapping
    public ResponseEntity<MessageResponse>
    sendMessage(
            @RequestBody
            MessageRequest request
    ) {
        return ResponseEntity.ok(
                messageService.sendMessage(
                        request
                )
        );
    }
    @GetMapping("/{senderId}/{receiverId}")
    public ResponseEntity<
            List<MessageResponse>
            >
    getChatHistory(
            @PathVariable
            Long senderId,
            @PathVariable
            Long receiverId
    ) {
        return ResponseEntity.ok(
                messageService.getChatHistory(
                        senderId,
                        receiverId
                )
        );
    }
    @PutMapping(
    "/delivered/{messageId}"
        )
        public ResponseEntity<Void>
        markDelivered(
        @PathVariable
        Long messageId
        ) {

        messageService
                .markDelivered(
                messageId
                );

        return ResponseEntity.ok()
                .build();
        }
        @PutMapping("/read/{messageId}")
        public ResponseEntity<Void>
        markRead(
                @PathVariable
                Long messageId
        ) {
        messageService
                .markRead(
                        messageId
                );
        return ResponseEntity.ok()
                .build();
        }
}