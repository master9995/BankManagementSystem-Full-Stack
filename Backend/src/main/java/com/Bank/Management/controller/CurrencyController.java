package com.Bank.Management.controller;

import com.Bank.Management.dto.CurrencyConversionRequest;
import com.Bank.Management.entity.Currency;
import com.Bank.Management.service.interfaces.CurrencyService;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/currencies")
public class CurrencyController {
    private final CurrencyService currencyService;
    public CurrencyController(CurrencyService currencyService) { this.currencyService = currencyService; }

    @PostMapping
    public Currency createCurrency(@RequestBody Currency currency) {
        return currencyService.createCurrency(currency);
    }

    @GetMapping
    public List<Currency> getAllCurrencies() { return currencyService.getAllCurrencies(); }

    @GetMapping("/by-code/{code}")
    public Currency findByCode(@PathVariable String code) { return currencyService.findByCode(code); }

    @GetMapping("/by-country/{countryName}")
    public Currency findByCountry(@PathVariable String countryName) {
        return currencyService.findByCountry(countryName);
    }

    @PostMapping("/convert")
    public BigDecimal convert(@RequestBody CurrencyConversionRequest request) {
        return currencyService.convert(request.getSourceCode(), request.getDestinationCode(), request.getAmount());
    }

    @GetMapping("/{id}")
    public Currency getCurrencyById(@PathVariable Long id) { return currencyService.getCurrencyById(id); }

    @PutMapping("/{id}")
    public Currency updateCurrency(@PathVariable Long id, @RequestBody Currency currency) {
        return currencyService.updateCurrency(id, currency);
    }

    @PutMapping("/{id}/rate")
    public Currency updateRate(@PathVariable Long id, @RequestParam BigDecimal rate) {
        return currencyService.updateRate(id, rate);
    }

    @DeleteMapping("/{id}")
    public void deleteCurrency(@PathVariable Long id) { currencyService.deleteCurrency(id); }
}
