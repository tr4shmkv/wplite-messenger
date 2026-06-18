package com.sahil.wplite.dto;

import java.time.LocalDateTime;

import com.sahil.wplite.entity.MessageStatus;
import com.sahil.wplite.entity.MessageType;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MessageResponse {
    private Long senderId;
    private Long receiverId;
    private Long id;
    private String senderUsername;
    private String receiverUsername;
    private String content;
    private String mediaUrl;
    private String fileName;
    private MessageType type;
    private MessageStatus status;
    private LocalDateTime timestamp;
}