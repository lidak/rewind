package com.example.rewind;

import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PersonController {
    private final HashMap<String, Person> people = new HashMap<>();
    @GetMapping("/person/{id}")
    public Person getPerson(@PathVariable String id) {
        return people.get(id);
    }

    @GetMapping("/person")
    public ArrayList<Person> getPeople() {
        return new ArrayList<>(this.people.values());
    }

    @PostMapping("/person")
    public Person createPerson(@RequestBody Person person) {
        people.put(person.getId(), person);
        return person;
    }
}