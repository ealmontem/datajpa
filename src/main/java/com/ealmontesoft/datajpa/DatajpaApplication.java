package com.ealmontesoft.datajpa;

import com.ealmontesoft.datajpa.entities.Person;
import com.ealmontesoft.datajpa.repositories.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class DatajpaApplication  implements CommandLineRunner {

    @Autowired
    private PersonRepository personRepository;

	public static void main(String[] args) {
		SpringApplication.run(DatajpaApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {

      //List<Person> persons = (List<Person>) personRepository.findAll();
       // List<Person> persons = (List<Person>) personRepository.findByProgrammingLanguage("Java");
      // List<Person> persons = (List<Person>) personRepository.findByLastName("Doe");
      //  List<Person> persons = (List<Person>) personRepository.buscarByProgrammingLanguage("andres","Java");
        //List<Person> persons = (List<Person>) personRepository.buscarByProgrammingLanguage("Java","guzman");
        List<Person> persons = personRepository.findByProgrammingLanguageAndLastName("Java", "guzman");
       persons.forEach(persona -> System.out.println(persona.getName() + " " + persona.getLastName()));

    }
}
