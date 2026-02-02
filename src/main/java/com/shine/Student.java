//package com.shine;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "StudentCrud")
//public  class Student {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "id")
//    long id;
//    @Column(name = "First_name", length = 70, nullable = false)
//    String name;
//    @Column(name = "Last_Name", length = 90)
//    String lastName;
//    @Column(name = "email", unique = true)
//    String email;
//
//    public Student() {
//    }
//
//    public Student(String name, String lastName, String email) {
//        this.name = name;
//        this.lastName = lastName;
//        this.email = email;
//    }
//
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getLastName() {
//        return lastName;
//    }
//
//    public void setLastName(String lastName) {
//        this.lastName = lastName;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//}