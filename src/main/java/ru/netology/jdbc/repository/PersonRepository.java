package ru.netology.jdbc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.netology.jdbc.entity.Person;
import ru.netology.jdbc.entity.PersonId;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    @Query(value = "SELECT * FROM persons WHERE LOWER(city_of_living) = LOWER(:city)", nativeQuery = true)
    List<Person> findByCityOfLivingIgnoreCase(@Param("city") String city);

    @Query(value = "SELECT * FROM persons WHERE age < :age ORDER BY age ASC", nativeQuery = true)
    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(@Param("age") int age);

    @Query(
            value = "SELECT * FROM persons WHERE LOWER(name) = LOWER(:name) AND LOWER(surname) = LOWER(:surname)",
            nativeQuery = true
    )
    Optional<Person> findByIdNameIgnoreCaseAndIdSurnameIgnoreCase(
            @Param("name") String name,
            @Param("surname") String surname
    );
}