package com.ealmontesoft.datajpa.repositories;

import com.ealmontesoft.datajpa.entities.Person;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;


public interface PersonRepository extends CrudRepository<Person, Long> {


    List<Person> findByProgrammingLanguage(String programmingLanguage);
    List<Person> findByLastName(String lastName);

    @Query("SELECT p FROM Person p WHERE p.name = :name AND p.programmingLanguage = :programmingLanguage")
    List<Person> buscarByProgrammingLanguage(String name, String programmingLanguage);

    @Query("SELECT p FROM Person p WHERE p.programmingLanguage = :programmingLanguage AND p.lastName = :lastName")
    List<Person> buscarPorProgrammingLanguageYLastName(String programmingLanguage, String lastName);


}
