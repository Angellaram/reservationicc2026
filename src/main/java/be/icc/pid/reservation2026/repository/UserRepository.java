package be.icc.pid.reservation2026.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import be.icc.pid.reservation2026.model.User;

public interface UserRepository extends CrudRepository<User, Long> {
	User findByLogin(String login);
	Optional<User> findByEmail(String email);
	List<User> findByLastname(String lastname);
	 
	User findById(long id);

	boolean existsByEmail(String email);
    boolean existsByLogin(String login);

}