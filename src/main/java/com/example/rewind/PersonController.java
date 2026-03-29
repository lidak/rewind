package com.example.rewind;

import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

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


    @PutMapping("/person/{id}") 
    public Person updatePerson(@RequestBody Person person, @PathVariable String id) {
        if (people.get(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person id" + id + "not found");
        }

        people.put(id, person);
        return person;
    }

    @DeleteMapping("/person/{id}")
    public Person deletePerson(@PathVariable String id) {
        if (people.get(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Can't delete person id" + id + " as it's not found");
        }
        Person personToDelete = people.get(id);
        people.remove(id);
        return personToDelete;
    }

    // Package-privat intentionally
    void deletePeople () { people.clear(); }
}