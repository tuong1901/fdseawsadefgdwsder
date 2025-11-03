package com.riverflow.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class UserLogin {
    @GetMapping("/login")
    public String login() {
        return "login";
    }

}
