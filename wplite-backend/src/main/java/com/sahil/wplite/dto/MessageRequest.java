package com.sahil.wplite.dto;

import com.sahil.wplite.entity.MessageType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageRequest {
    private Long senderId;
    private Long receiverId;
    private String content;
    private String mediaUrl;
    private String fileName;
    private MessageType type;
}