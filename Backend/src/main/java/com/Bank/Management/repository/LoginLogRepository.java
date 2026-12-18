package com.Bank.Management.repository;

import com.Bank.Management.entity.LoginLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoginLogRepository extends JpaRepository<LoginLog, Long> {

    List<LoginLog> findByUser_UserId(Long userId);
}