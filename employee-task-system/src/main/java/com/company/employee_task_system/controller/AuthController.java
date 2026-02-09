package com.company.employee_task_system.controller;

import com.company.employee_task_system.dto.LoginRequest;
import com.company.employee_task_system.dto.LoginResponse;
import com.company.employee_task_system.dto.RegisterRequest;
import com.company.employee_task_system.services.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public void Register(@RequestBody RegisterRequest request){
        authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){
        return authService.login(request);
    }

}
