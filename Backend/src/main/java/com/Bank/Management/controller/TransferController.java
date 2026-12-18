package com.Bank.Management.controller;

import com.Bank.Management.dto.TransferRequest;
import com.Bank.Management.entity.Transfer;
import com.Bank.Management.service.interfaces.TransferService;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {
    private final TransferService transferService;

    public TransferController(TransferService transferService) { this.transferService = transferService; }

    @PostMapping
    public Transfer createTransfer(@RequestBody TransferRequest request, Principal principal) {
        return transferService.createTransfer(request, principal.getName());
    }

    @GetMapping
    public List<Transfer> getAllTransfers() { return transferService.getAllTransfers(); }

    @GetMapping("/source/{clientId}")
    public List<Transfer> getTransfersBySourceClient(@PathVariable Long clientId) {
        return transferService.getTransfersBySourceClient(clientId);
    }

    @GetMapping("/destination/{clientId}")
    public List<Transfer> getTransfersByDestinationClient(@PathVariable Long clientId) {
        return transferService.getTransfersByDestinationClient(clientId);
    }

    @GetMapping("/{id}")
    public Transfer getTransferById(@PathVariable Long id) { return transferService.getTransferById(id); }
}
