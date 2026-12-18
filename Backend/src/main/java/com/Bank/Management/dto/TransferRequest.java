package com.Bank.Management.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Setter
@Getter
public class TransferRequest {
    private Long sourceClientId;
    private Long destinationClientId;
    private BigDecimal amount;


}
