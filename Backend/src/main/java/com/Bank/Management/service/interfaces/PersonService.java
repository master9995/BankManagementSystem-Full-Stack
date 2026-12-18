package com.Bank.Management.service.interfaces;

import com.Bank.Management.entity.Person;
import java.util.List;

public interface PersonService {

    Person createPerson(Person person);

    Person getPersonById(Long id);

    List<Person> getAllPersons();

    Person updatePerson(Long id, Person person);

    void deletePerson(Long id);
}