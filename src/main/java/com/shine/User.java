//package com.shine;
//
//import jakarta.persistence.*;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//@Entity
//public class User {
//
//    private static final Logger log = LoggerFactory.getLogger(User.class);
//
//    @Id
//    @GeneratedValue
//    private int id;
//
//    private String userName;
//    private String firstName;
//    private String lastName;
//
//    @Transient
//    private String fullName;
//
//    public User() {
//    }
//
//    // getters & setters
//
//    @PrePersist
//    public void logNewUserAttempt() {
//        log.info("Attempting to add new user with username: {}", userName);
//    }
//
//    @PostPersist
//    public void logNewUserAdded() {
//        log.info("Added user '{}' with ID: {}", userName, id);
//    }
//
//    @PostLoad
//    public void loadFullName() {
//        fullName = firstName + " " + lastName;
//    }
//}
