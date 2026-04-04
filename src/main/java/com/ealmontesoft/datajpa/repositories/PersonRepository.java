package com.ealmontesoft.datajpa.repositories;

import com.ealmontesoft.datajpa.entities.Person;
import org.springframework.data.repository.CrudRepository;


public interface PersonRepository extends CrudRepository<Person, Long> {

}
