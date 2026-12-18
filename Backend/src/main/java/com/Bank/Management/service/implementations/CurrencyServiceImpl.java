package com.Bank.Management.service.implementations;

import com.Bank.Management.entity.Currency;
import com.Bank.Management.repository.CurrencyRepository;
import com.Bank.Management.service.interfaces.CurrencyService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class CurrencyServiceImpl implements CurrencyService {

    private final CurrencyRepository currencyRepository;

    public CurrencyServiceImpl(CurrencyRepository currencyRepository) {
        this.currencyRepository = currencyRepository;
    }

    @Override
    public Currency createCurrency(Currency currency) {
        if (currency == null) {
            throw badRequest("Currency data is required");
        }

        String code = normalize(currency.getCurrencyCode());
        validateName(currency.getCurrencyName());
        validateRate(currency.getRate());

        if (currencyRepository.existsByCurrencyCode(code)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Currency code already exists"
            );
        }

        currency.setCurrencyCode(code);
        currency.setCurrencyName(currency.getCurrencyName().trim());

        return currencyRepository.save(currency);
    }

    @Override
    public Currency getCurrencyById(Long id) {
        if (id == null) {
            throw badRequest("Currency ID is required");
        }

        return currencyRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Currency not found"
                ));
    }

    @Override
    public Currency findByCode(String code) {
        String normalizedCode = normalize(code);

        return currencyRepository.findByCurrencyCode(normalizedCode)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Currency not found"
                ));
    }

    @Override
    public Currency findByCountry(String countryName) {
        if (countryName == null || countryName.isBlank()) {
            throw badRequest("Country name is required");
        }

        return currencyRepository
                .findFirstByCountries_CountryNameIgnoreCase(countryName.trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Currency for country not found"
                ));
    }

    @Override
    public List<Currency> getAllCurrencies() {
        return currencyRepository.findAll();
    }

    @Override
    public Currency updateCurrency(Long id, Currency currency) {
        if (currency == null) {
            throw badRequest("Currency data is required");
        }

        Currency existing = getCurrencyById(id);
        String code = normalize(currency.getCurrencyCode());
        validateName(currency.getCurrencyName());
        validateRate(currency.getRate());

        boolean codeBelongsToAnotherCurrency =
                currencyRepository.findByCurrencyCode(code)
                        .map(found -> !found.getCurrencyId().equals(id))
                        .orElse(false);

        if (codeBelongsToAnotherCurrency) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Currency code already exists"
            );
        }

        existing.setCurrencyCode(code);
        existing.setCurrencyName(currency.getCurrencyName().trim());
        existing.setRate(currency.getRate());

        return currencyRepository.save(existing);
    }

    @Override
    public Currency updateRate(Long id, BigDecimal rate) {
        validateRate(rate);

        Currency currency = getCurrencyById(id);
        currency.setRate(rate);

        return currencyRepository.save(currency);
    }

    @Override
    public BigDecimal convert(
            String sourceCode,
            String destinationCode,
            BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw badRequest("Amount must be greater than zero");
        }

        Currency source = findByCode(sourceCode);
        Currency destination = findByCode(destinationCode);

        validateRate(source.getRate());
        validateRate(destination.getRate());

        // Rates represent the amount of each currency equal to one USD.
        return amount
                .divide(source.getRate(), 10, RoundingMode.HALF_UP)
                .multiply(destination.getRate())
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public void deleteCurrency(Long id) {
        Currency currency = getCurrencyById(id);

        try {
            currencyRepository.delete(currency);
        } catch (org.springframework.dao.DataIntegrityViolationException exception) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Currency is linked to one or more countries"
            );
        }
    }

    private String normalize(String code) {
        if (code == null || code.isBlank()) {
            throw badRequest("Currency code is required");
        }

        String normalizedCode = code.trim().toUpperCase();

        if (normalizedCode.length() != 3) {
            throw badRequest("Currency code must contain exactly 3 characters");
        }

        return normalizedCode;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw badRequest("Currency name is required");
        }

        if (name.trim().length() > 100) {
            throw badRequest("Currency name cannot exceed 100 characters");
        }
    }

    private void validateRate(BigDecimal rate) {
        if (rate == null || rate.compareTo(BigDecimal.ZERO) <= 0) {
            throw badRequest("Currency rate must be greater than zero");
        }
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}