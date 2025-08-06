package com.example.journalApp.controller;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.journalApp.entity.User;
import com.example.journalApp.repository.UserEntryRepository;
import com.example.journalApp.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

  @Autowired
  private UserService userService;

  @Autowired
  private UserEntryRepository userEntryRepository;


  @PutMapping
  public ResponseEntity<?> updateUser(@RequestBody User user) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    String username = authentication.getName();
    User userInDb = userService.findByUsername(username);
    userInDb.setUsername(user.getUsername());
    userInDb.setPassword(user.getPassword());
    userService.saveEntry(userInDb);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

 @DeleteMapping
  public boolean DeleteUser(@PathVariable ObjectId myId) {
    Authentication authentication =SecurityContextHolder.getContext().getAuthentication();
    String username = authentication.getName();
    userEntryRepository.deleteByUsername(username);

    
    return true;

  }




}
