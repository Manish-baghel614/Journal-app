package com.example.journalApp.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.journalApp.entity.User;

public interface UserEntryRepository extends MongoRepository<User,ObjectId> {

    User findByUsername(String username);

    void deleteByUsername(String username);
    

}
