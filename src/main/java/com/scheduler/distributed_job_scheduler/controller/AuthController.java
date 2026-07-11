package com.scheduler.distributed_job_scheduler.controller;

import com.scheduler.distributed_job_scheduler.dto.LoginRequest;
import com.scheduler.distributed_job_scheduler.dto.RegisterRequest;
import com.scheduler.distributed_job_scheduler.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        System.out.println("AUTH CONTROLLER HIT");
        return authService.login(
    request.getEmail().trim(),request.getPassword().trim());
    }
}