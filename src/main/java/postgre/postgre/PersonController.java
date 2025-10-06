package postgre.postgre;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import postgre.postgre.model.Person;
import postgre.postgre.repo.PersonRepo;

import static java.nio.file.Files.delete;

@RestController
public class PersonController {

    @Autowired
    private PersonRepo personRepo;

    @PostMapping("/addPerson")
    public Person addPerson(@RequestBody Person person) {
        return personRepo.save(person);
    }

    @GetMapping("/getPersons")
    public Iterable<Person> getPersons() {
        return personRepo.findAll();
    }

    @PostMapping("/deletePerson")
    public String deletePerson(@RequestBody Person person) {
        personRepo.deleteById(person.getId());
        return "Person deleted with id: " + person.getId();
    }

    @PostMapping("/updatePerson")
    public Person updatePerson(@RequestBody Person person) {
        Person existingPerson = personRepo.findById(person.getId()).orElse(null);
        if (existingPerson != null) {
            existingPerson.setName(person.getName());
            return personRepo.save(existingPerson);
        } else {
            return null; // or throw an exception
        }
    }

}
