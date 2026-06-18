package com.sahil.wplite.dto;

import com.sahil.wplite.entity.MessageStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class StatusUpdate {
    private Long messageId;
    private MessageStatus status;
}