package com.Bank.Management.service.implementations;

import com.Bank.Management.entity.Client;
import com.Bank.Management.entity.Person;
import com.Bank.Management.repository.ClientRepository;
import com.Bank.Management.repository.PersonRepository;
import com.Bank.Management.service.interfaces.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final PersonRepository personRepository;

    public ClientServiceImpl(
            ClientRepository clientRepository,
            PersonRepository personRepository) {
        this.clientRepository = clientRepository;
        this.personRepository = personRepository;
    }

    @Override
    public Client createClient(Client client, Long personId) {
        if (client == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Client data is required"
            );
        }

        if (personId == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Person ID is required"
            );
        }

        if (client.getAccountNumber() == null
                || client.getAccountNumber().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Account number is required"
            );
        }

        if (client.getPinCode() == null || client.getPinCode().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "PIN code is required"
            );
        }

        Person person = personRepository.findById(personId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Person not found"
                ));

        client.setPerson(person);
        client.setAccountNumber(client.getAccountNumber().trim());
        client.setAccountBalance(BigDecimal.ZERO);

        return clientRepository.save(client);
    }

    @Override
    public Client getClientById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Client not found"
                ));
    }

    @Override
    public Client findByAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Account number is required"
            );
        }

        return clientRepository.findByAccountNumber(accountNumber.trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Client not found"
                ));
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public BigDecimal getTotalBalance() {
        return clientRepository.findAll().stream()
                .map(Client::getAccountBalance)
                .filter(balance -> balance != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public Client updateClient(Long id, Client client) {
        if (client == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Client data is required"
            );
        }

        Client existing = getClientById(id);

        if (client.getAccountNumber() == null
                || client.getAccountNumber().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Account number is required"
            );
        }

        existing.setAccountNumber(client.getAccountNumber().trim());

        if (client.getPinCode() != null && !client.getPinCode().isBlank()) {
            existing.setPinCode(client.getPinCode());
        }

        return clientRepository.save(existing);
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.delete(getClientById(id));
    }

    @Override
    @Transactional
    public Client deposit(Long id, BigDecimal amount) {
        validateAmount(amount);

        Client client = getClientById(id);
        client.setAccountBalance(client.getAccountBalance().add(amount));

        return clientRepository.save(client);
    }

    @Override
    @Transactional
    public Client withdraw(Long id, BigDecimal amount) {
        validateAmount(amount);

        Client client = getClientById(id);

        if (client.getAccountBalance().compareTo(amount) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient balance"
            );
        }

        client.setAccountBalance(client.getAccountBalance().subtract(amount));

        return clientRepository.save(client);
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Amount must be greater than zero"
            );
        }
    }
}