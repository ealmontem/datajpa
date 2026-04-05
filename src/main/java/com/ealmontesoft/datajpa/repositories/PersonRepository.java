package com.ealmontesoft.datajpa.repositories;

import com.ealmontesoft.datajpa.entities.Person;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;


public interface PersonRepository extends CrudRepository<Person, Long> {

    @Query("SELECT p FROM Person p WHERE p.id = :id")
    Optional<Person> findOne(Long id);

    @Query("SELECT p FROM Person p WHERE p.name = :name")
    Optional<Person> findOneName(String name);

    @Query("SELECT p FROM Person p WHERE p.name like  %:name%")
    Optional<Person> findOneLikeName(String name);


    Optional<Person> findByNameContaining(String name);


//    List<Person> findByProgrammingLanguage(String programmingLanguage);
//    List<Person> findByLastName(String lastName);

    List<Person> findByProgrammingLanguageAndLastName(String programmingLanguage, String lastName);

    @Query("SELECT p FROM Person p WHERE p.programmingLanguage = :programmingLanguage AND p.lastName = :lastName")
    List<Person> buscarByProgrammingLanguage(String programmingLanguage, String lastName);

    @Query("SELECT p.name, p.programmingLanguage FROM Person p WHERE p.programmingLanguage = :programmingLanguage AND p.lastName = :lastName")
    List<Object[]> obtenerPersonData(String programmingLanguage, String lastName);




}
