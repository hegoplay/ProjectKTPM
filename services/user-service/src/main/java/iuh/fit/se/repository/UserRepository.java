package iuh.fit.se.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import iuh.fit.se.model.User;

public interface UserRepository extends MongoRepository<User, String>{

}
