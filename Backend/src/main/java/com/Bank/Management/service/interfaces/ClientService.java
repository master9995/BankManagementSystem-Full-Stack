package com.Bank.Management.service.interfaces;

import com.Bank.Management.entity.Client;
import java.math.BigDecimal;
import java.util.List;

public interface ClientService {
    Client createClient(Client client, Long personId);
    Client getClientById(Long id);
    Client findByAccountNumber(String accountNumber);
    List<Client> getAllClients();
    BigDecimal getTotalBalance();
    Client updateClient(Long id, Client client);
    void deleteClient(Long id);
    Client deposit(Long clientId, BigDecimal amount);
    Client withdraw(Long clientId, BigDecimal amount);
}
