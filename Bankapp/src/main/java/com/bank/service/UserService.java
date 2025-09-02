package com.bank.service;

import com.bank.Bankapp.entity.User;
import com.bank.Bankapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

@Service
public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository repo;

    public User save(User u) {
        logger.info("Saving user: {}", u);
        return repo.save(u);
    }

    public List<User> getAll() {
        logger.info("Fetching all users");
        return repo.findAll();
    }

    public User getById(String id) {
        logger.info("Fetching user by id: {}", id);
        return (repo.findById(id)).orElse(null);
    }

    public void delete(String id) {
        logger.info("Deleting user by id: {}", id);
        repo.deleteById(id);
    }
}
