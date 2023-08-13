package com.hilfritz.jpah2.controller;

import com.hilfritz.jpah2.model.Person;
import com.hilfritz.jpah2.repo.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.Optional;

@RestController
@RequestMapping("/api/people")
public class PersonRestController {

    @Autowired
    private PersonRepository personRepository;

    @GetMapping("/")
    public String index() {
        return "hello world";
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllPeople() {
        return ResponseEntity.ok(personRepository.findAll().toString());
    }
    @GetMapping("/add")
    public ResponseEntity<String> addPerson(@RequestParam String name) {
        // Convert the name to lowercase for case-insensitive comparison
        String lowerCaseName = name.toLowerCase();

        // Check if the name is already used
        Optional<Person> existingPerson = personRepository.findByNameIgnoreCase(lowerCaseName);
        if (existingPerson.isPresent()) {
            return ResponseEntity.badRequest().body("Username already taken");
        }

        // Create a new person
        Person newPerson = new Person();
        newPerson.setName(lowerCaseName);
        personRepository.save(newPerson);

        return ResponseEntity.ok("Person added successfully");
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getPersonById(@PathVariable Long id) {
        Optional<Person> personOptional = personRepository.findById(id);

        if (personOptional.isPresent()) {
            Person person = personOptional.get();
            return ResponseEntity.ok(person.toString());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getPersonIdByName(@PathVariable String name) {
        String lowerCaseName = name.toLowerCase();

        Optional<Person> personOptional = personRepository.findByNameIgnoreCase(lowerCaseName);

        if (personOptional.isPresent()) {
            Person person = personOptional.get();
            return ResponseEntity.ok(person.getId());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
