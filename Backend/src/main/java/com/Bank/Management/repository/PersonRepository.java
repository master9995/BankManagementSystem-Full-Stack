package com.Bank.Management.repository;

import com.Bank.Management.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository
        extends JpaRepository<Person, Long> {
}