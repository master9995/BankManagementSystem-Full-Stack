package com.Bank.Management.service.implementations;

import com.Bank.Management.entity.LoginLog;
import com.Bank.Management.entity.User;
import com.Bank.Management.repository.LoginLogRepository;
import com.Bank.Management.repository.UserRepository;
import com.Bank.Management.service.interfaces.LoginService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class LoginServiceImpl implements LoginService {

    private final UserRepository userRepository;
    private final LoginLogRepository loginLogRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginServiceImpl(
            UserRepository userRepository,
            LoginLogRepository loginLogRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.loginLogRepository = loginLogRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public User login(String username, String password) {
        if (username == null || username.isBlank()
                || password == null || password.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid username or password"
            );
        }

        User user = userRepository.findByUsername(username.trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Invalid username or password"
                ));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid username or password"
            );
        }

        LoginLog loginLog = new LoginLog();
        loginLog.setUser(user);
        loginLogRepository.save(loginLog);

        return user;
    }
}