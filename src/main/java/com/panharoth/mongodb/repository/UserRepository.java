package com.panharoth.mongodb.repository;

import com.panharoth.mongodb.filter.FilterableRepository;
import com.panharoth.mongodb.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String>, FilterableRepository<User> {
  Optional<User> findUserById(String id);

  @Query("{name: {$regex: ?0, $options: 'i'}}")
  List<User> filterByName(String name);

  @Query("{ $and: [{ city: ?0}, { age: { $lt: ?1 } }] }")
  List<User> filter(String city, Integer age);
}
