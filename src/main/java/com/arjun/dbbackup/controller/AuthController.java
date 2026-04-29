package com.arjun.dbbackup.controller;

import com.arjun.dbbackup.model.User;
import com.arjun.dbbackup.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        return service.register(user);

    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return service.login(user);
    }

}