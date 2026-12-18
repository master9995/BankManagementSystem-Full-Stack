package com.Bank.Management.service.interfaces;

import com.Bank.Management.entity.Country;

import java.util.List;

public interface CountryService {

    Country createCountry(Country country);

    Country getCountryById(Long id);

    List<Country> getAllCountries();

    Country updateCountry(Long id, Country country);

    void deleteCountry(Long id);
}