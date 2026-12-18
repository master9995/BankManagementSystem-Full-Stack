package com.Bank.Management.service.interfaces;

import com.Bank.Management.entity.Currency;
import java.math.BigDecimal;
import java.util.List;

public interface CurrencyService {
    Currency createCurrency(Currency currency);
    Currency getCurrencyById(Long id);
    Currency findByCode(String code);
    Currency findByCountry(String countryName);
    List<Currency> getAllCurrencies();
    Currency updateCurrency(Long id, Currency currency);
    Currency updateRate(Long id, BigDecimal rate);
    BigDecimal convert(String sourceCode, String destinationCode, BigDecimal amount);
    void deleteCurrency(Long id);
}
