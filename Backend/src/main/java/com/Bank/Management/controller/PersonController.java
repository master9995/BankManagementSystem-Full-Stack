package com.Bank.Management.controller;

import com.Bank.Management.entity.Person;
import com.Bank.Management.service.interfaces.PersonService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }


    @PostMapping
    public Person createPerson(@RequestBody Person person) {
        return personService.createPerson(person);
    }


    @GetMapping("/{id}")
    public Person getPersonById(@PathVariable Long id) {
        return personService.getPersonById(id);
    }


    @GetMapping
    public List<Person> getAllPersons() {
        return personService.getAllPersons();
    }


    @PutMapping("/{id}")
    public Person updatePerson(@PathVariable Long id, @RequestBody Person person) {

        return personService.updatePerson(id, person);
    }


    @DeleteMapping("/{id}")
    public void deletePerson(@PathVariable Long id) {
        personService.deletePerson(id);
    }
}