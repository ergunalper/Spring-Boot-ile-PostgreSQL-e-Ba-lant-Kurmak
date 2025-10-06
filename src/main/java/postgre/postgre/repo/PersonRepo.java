package postgre.postgre.repo;

import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.jpa.repository.JpaRepository;
import postgre.postgre.model.Person;


@RepositoryRestResource
public interface PersonRepo extends JpaRepository<Person, Long> {


}
