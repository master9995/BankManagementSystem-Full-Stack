package com.Bank.Management.repository;

import com.Bank.Management.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientRepository
        extends JpaRepository<Client, Long> {

    Optional<Client> findByAccountNumber(String accountNumber);

    boolean existsByAccountNumber(String accountNumber);
}