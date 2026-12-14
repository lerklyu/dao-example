package ru.netology.jdbc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.jdbc.entity.Person;
import ru.netology.jdbc.entity.PersonId;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    List<Person> findByCityOfLivingIgnoreCase(String city);

    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(int age);

    Optional<Person> findByIdNameIgnoreCaseAndIdSurnameIgnoreCase(String name, String surname);
}