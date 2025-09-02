package com.bank.Bankapp.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.bank.Bankapp.entity.User;

public interface UserRepository extends MongoRepository<User, String> {

    List<User> findAll();

    // Object findById(String id);

    void deleteById(String id);

    User save(User u);

}
