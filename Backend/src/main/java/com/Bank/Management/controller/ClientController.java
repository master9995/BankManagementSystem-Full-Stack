package com.Bank.Management.controller;

import com.Bank.Management.entity.Client;
import com.Bank.Management.service.interfaces.ClientService;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {
    private final ClientService clientService;

    public ClientController(ClientService clientService) { this.clientService = clientService; }

    @PostMapping
    public Client createClient(@RequestParam Long personId, @RequestBody Client client) {
        return clientService.createClient(client, personId);
    }

    @GetMapping
    public List<Client> getAllClients() { return clientService.getAllClients(); }

    @GetMapping("/total-balance")
    public BigDecimal getTotalBalance() { return clientService.getTotalBalance(); }

    @GetMapping("/by-account/{accountNumber}")
    public Client findByAccountNumber(@PathVariable String accountNumber) {
        return clientService.findByAccountNumber(accountNumber);
    }

    @GetMapping("/{id}")
    public Client getClientById(@PathVariable Long id) { return clientService.getClientById(id); }

    @PutMapping("/{id}")
    public Client updateClient(@PathVariable Long id, @RequestBody Client client) {
        return clientService.updateClient(id, client);
    }

    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) { clientService.deleteClient(id); }

    @PostMapping("/{id}/deposit")
    public Client deposit(@PathVariable Long id, @RequestParam BigDecimal amount) {
        return clientService.deposit(id, amount);
    }

    @PostMapping("/{id}/withdraw")
    public Client withdraw(@PathVariable Long id, @RequestParam BigDecimal amount) {
        return clientService.withdraw(id, amount);
    }
}
