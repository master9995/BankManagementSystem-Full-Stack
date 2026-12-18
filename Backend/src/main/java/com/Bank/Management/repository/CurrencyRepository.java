package com.Bank.Management.repository;

import com.Bank.Management.entity.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CurrencyRepository extends JpaRepository<Currency, Long> {
    Optional<Currency> findByCurrencyCode(String currencyCode);
    Optional<Currency> findFirstByCountries_CountryNameIgnoreCase(String countryName);
    boolean existsByCurrencyCode(String currencyCode);
}
