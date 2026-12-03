package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.PersonService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class PersonController {

    private final PersonService personService;

    
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    // Wyświetlenie listy wszystkich osób
    @GetMapping("/people")
    public String getPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people";
    }

    // Wyświetlenie pojedynczej osoby
    @GetMapping("/people/{index}")
    public String getPerson(@PathVariable int index, Model model) {
        Person person = personService.getPerson(index);
        model.addAttribute("person", person);
        return "person";
    }

    // Otwarcie formularza dodawania osoby
    @GetMapping("/people/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "add-person";
    }

    // Obsługa formularza i dodanie osoby
    @PostMapping("/people/add")
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }

}
