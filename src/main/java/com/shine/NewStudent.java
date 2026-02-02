//package com.shine;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name="NewStudent")
//public class NewStudent {
//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
//    int Id;
//
//    @Column(name = "Name", nullable = false , length = 50)
//    String name;
//
//    @Column(name="Email",nullable = false , unique = true , length = 100)
//    String email;
//
//    public NewStudent(String name, String email) {
//        this.name = name;
//        this.email = email;
//    }
//
//    public int getId() {
//        return Id;
//    }
//
//    public void setId(int id) {
//        Id = id;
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
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//}
