package com.ealmontesoft.datajpa;

import com.ealmontesoft.datajpa.entities.Person;
import com.ealmontesoft.datajpa.repositories.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class DatajpaApplication  implements CommandLineRunner {

    @Autowired
    private PersonRepository personRepository;

	public static void main(String[] args) {
		SpringApplication.run(DatajpaApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        findOne();

    }

    public void findOne() {
//        Person person = null; //personRepository.findById(2L).orElseThrow();
//        Optional<Person> optionalPerson = personRepository.findById(19L);
//        if (optionalPerson.isPresent()) {
//            person = optionalPerson.get();
//            System.out.println(person);
//        } else {
//            System.out.println("No se encontro la persona");
//        }
        //personRepository.findById(1L).ifPresent(System.out::println);
        //personRepository.findOne(3L).ifPresent(System.out::println);
        //personRepository.findOneName("John").ifPresent(System.out::println);
        //personRepository.findOneLikeName("Ma").ifPresent(System.out::println);
        //personRepository.findByName("Maria").ifPresent(System.out::println);
        personRepository.findByNameContaining("Maria").ifPresent(System.out::println);

    }

    public void list() {
        //List<Person> persons = personRepository.findByProgrammingLanguageAndLastName("Java", "guzman");
        List<Object[]> persons = personRepository.obtenerPersonData("Java","guzman");
        persons.forEach(persona -> System.out.println(persona[0] + " es un experto en " + persona[1]));
    }
}
