package com.Bank.Management.service.implementations;

import com.Bank.Management.entity.Country;
import com.Bank.Management.repository.CountryRepository;
import com.Bank.Management.service.interfaces.CountryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryServiceImpl implements CountryService {

    private final CountryRepository countryRepository;

    public CountryServiceImpl(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    public Country createCountry(Country country) {
        return countryRepository.save(country);
    }

    @Override
    public Country getCountryById(Long id) {
        return countryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Country not found"));
    }

    @Override
    public List<Country> getAllCountries() {
        return countryRepository.findAll();
    }

    @Override
    public Country updateCountry(Long id, Country country) {
        Country existingCountry = getCountryById(id);

        existingCountry.setCountryName(country.getCountryName());
        existingCountry.setCurrency(country.getCurrency());

        return countryRepository.save(existingCountry);
    }

    @Override
    public void deleteCountry(Long id) {
        Country country = getCountryById(id);
        countryRepository.delete(country);
    }
}