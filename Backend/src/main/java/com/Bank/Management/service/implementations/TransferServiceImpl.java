package com.Bank.Management.service.implementations;

import com.Bank.Management.dto.TransferRequest;
import com.Bank.Management.entity.Client;
import com.Bank.Management.entity.Transfer;
import com.Bank.Management.entity.User;
import com.Bank.Management.repository.ClientRepository;
import com.Bank.Management.repository.TransferRepository;
import com.Bank.Management.repository.UserRepository;
import com.Bank.Management.service.interfaces.TransferService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@Service
public class TransferServiceImpl implements TransferService {
    private final TransferRepository transferRepository;
    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    public TransferServiceImpl(TransferRepository transferRepository,
                               ClientRepository clientRepository,
                               UserRepository userRepository) {
        this.transferRepository = transferRepository;
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public Transfer createTransfer(TransferRequest request, String username) {
        BigDecimal amount = request.getAmount();
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount must be greater than zero");
        }
        if (request.getSourceClientId() == null || request.getDestinationClientId() == null
                || request.getSourceClientId().equals(request.getDestinationClientId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Choose two different client accounts");
        }

        Client source = clientRepository.findById(request.getSourceClientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Source client not found"));
        Client destination = clientRepository.findById(request.getDestinationClientId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Destination client not found"));
        if (source.getAccountBalance().compareTo(amount) < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient source balance");
        }
        User performer = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));

        source.setAccountBalance(source.getAccountBalance().subtract(amount));
        destination.setAccountBalance(destination.getAccountBalance().add(amount));
        clientRepository.save(source);
        clientRepository.save(destination);

        Transfer transfer = new Transfer();
        transfer.setSourceClient(source);
        transfer.setDestinationClient(destination);
        transfer.setAmount(amount);
        transfer.setSourceBalanceAfter(source.getAccountBalance());
        transfer.setDestinationBalanceAfter(destination.getAccountBalance());
        transfer.setPerformedBy(performer);
        return transferRepository.save(transfer);
    }

    @Override
    public Transfer getTransferById(Long id) {
        return transferRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Transfer not found"));
    }
    @Override
    public List<Transfer> getAllTransfers() { return transferRepository.findAll(); }
    @Override
    public List<Transfer> getTransfersBySourceClient(Long clientId) {
        return transferRepository.findBySourceClient_ClientId(clientId);
    }
    @Override
    public List<Transfer> getTransfersByDestinationClient(Long clientId) {
        return transferRepository.findByDestinationClient_ClientId(clientId);
    }
}
