package com.Bank.Management.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Setter
@Getter
public class CurrencyConversionRequest {
    private String sourceCode;
    private String destinationCode;
    private BigDecimal amount;


}
