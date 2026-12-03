package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.model.Person;

import jakarta.annotation.PostConstruct;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {

    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();

        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }

    // Pobranie wszystkich osób
    public List<Person> getPeople() {
        return people;
    }

    // Pobranie osoby po indeksie
    public Person getPerson(int index) {
        return people.get(index);
    }

    // Dodanie nowej osoby
    public void addPerson(Person person) {
        people.add(person);
    }

    // Zmiana osoby na wskazanym indeksie
    public void setPerson(int index, Person person) {
        people.set(index, person);
    }

    // Usunięcie osoby
    public void removePerson(int index) {
        people.remove(index);
    }
}