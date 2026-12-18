package com.Bank.Management.controller;

import com.Bank.Management.dto.LoginRequest;
import com.Bank.Management.entity.User;
import com.Bank.Management.service.interfaces.LoginService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        return loginService.login(
                request.getUsername(),
                request.getPassword()
        );
    }
}