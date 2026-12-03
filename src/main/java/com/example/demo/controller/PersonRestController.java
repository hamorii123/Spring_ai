package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.PersonService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonRestController {

    private final PersonService personService;

    public PersonRestController(PersonService personService) {
        this.personService = personService;
    }

    // GET - pobranie wszystkich osób
    @GetMapping
    public ResponseEntity<List<Person>> getPeople() {
        return ResponseEntity.ok(personService.getPeople());
    }

    // GET - pobranie osoby o podanym indeksie
    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        if (index < 0 || index >= personService.getPeople().size()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(personService.getPerson(index));
    }

    // POST - dodanie nowej osoby
    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        personService.addPerson(person);
        return ResponseEntity.ok(person);
    }

    // PUT - aktualizacja osoby
    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(
            @PathVariable int index,
            @RequestBody Person person) {

        if (index < 0 || index >= personService.getPeople().size()) {
            return ResponseEntity.notFound().build();
        }

        personService.setPerson(index, person);
        return ResponseEntity.ok(person);
    }

    // DELETE - usunięcie osoby
    @DeleteMapping("/{index}")
    public ResponseEntity<Void> removePerson(@PathVariable int index) {
        if (index < 0 || index >= personService.getPeople().size()) {
            return ResponseEntity.notFound().build();
        }

        personService.removePerson(index);
        return ResponseEntity.noContent().build();
    }
}