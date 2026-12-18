package com.Bank.Management.repository;

import com.Bank.Management.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, Long> {

    List<Transfer> findBySourceClient_ClientId(Long clientId);

    List<Transfer> findByDestinationClient_ClientId(Long clientId);
}