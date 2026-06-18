package com.sahil.wplite.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PresenceMessage {
    private Long userId;
    private boolean online;
}