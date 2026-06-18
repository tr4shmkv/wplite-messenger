package com.sahil.wplite.controller;

import java.util.Set;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sahil.wplite.service.OnlineUserService;

@RestController
@RequestMapping("/api/online-users")
@CrossOrigin
public class OnlineUserController {
    private final OnlineUserService
            onlineUserService;
    public OnlineUserController(
            OnlineUserService onlineUserService
    ) {
        this.onlineUserService =
                onlineUserService;
    }
    @GetMapping
    public Set<Long> getOnlineUsers() {

        return onlineUserService
                .getOnlineUsers();

    }
}
