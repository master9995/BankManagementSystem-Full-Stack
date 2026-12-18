package com.Bank.Management.service.interfaces;

import com.Bank.Management.dto.TransferRequest;
import com.Bank.Management.entity.Transfer;
import java.util.List;

public interface TransferService {
    Transfer createTransfer(TransferRequest request, String username);
    Transfer getTransferById(Long id);
    List<Transfer> getAllTransfers();
    List<Transfer> getTransfersBySourceClient(Long clientId);
    List<Transfer> getTransfersByDestinationClient(Long clientId);
}
