package com.Bank.Management.controller;

import com.Bank.Management.entity.LoginLog;
import com.Bank.Management.repository.LoginLogRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/login-logs")
public class LoginLogController {
    private final LoginLogRepository loginLogRepository;

    public LoginLogController(LoginLogRepository loginLogRepository) {
        this.loginLogRepository = loginLogRepository;
    }

    @GetMapping
    public List<LoginLog> getAllLoginLogs() { return loginLogRepository.findAll(); }

    @GetMapping("/user/{userId}")
    public List<LoginLog> getLoginLogsByUser(@PathVariable Long userId) {
        return loginLogRepository.findByUser_UserId(userId);
    }
}
