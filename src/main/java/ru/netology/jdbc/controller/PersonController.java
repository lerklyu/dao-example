package ru.netology.jdbc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.netology.jdbc.entity.Person;
import ru.netology.jdbc.entity.PersonId;
import ru.netology.jdbc.repository.PersonRepository;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @GetMapping("/by-city")
    public List<Person> getPersonsByCity(@RequestParam("city") String city) {
        return personRepository.findByCityOfLivingIgnoreCase(city);
    }

    @GetMapping("/by-age")
    public List<Person> getPersonsByAgeLessThan(@RequestParam("age") int age) {
        return personRepository.findByIdAgeLessThanOrderByIdAgeAsc(age);
    }

    @GetMapping("/by-name-and-surname")
    public ResponseEntity<Person> getPersonByNameAndSurname(
            @RequestParam("name") String name,
            @RequestParam("surname") String surname
    ) {
        return personRepository.findByIdNameIgnoreCaseAndIdSurnameIgnoreCase(name, surname)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    @PostMapping
    public Person createPerson(@RequestBody Person person) {
        return personRepository.save(person);
    }

    @DeleteMapping
    public ResponseEntity<Void> deletePerson(
            @RequestParam("name") String name,
            @RequestParam("surname") String surname,
            @RequestParam("age") int age
    ) {
        PersonId id = new PersonId(name, surname, age);
        if (!personRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        personRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}