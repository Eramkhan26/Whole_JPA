//package com.shine;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name="Students")
//class NewStudent {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "Id")
//    private int id;
//
//    @Column(name = "First Name" , nullable = false , length = 60)
//    private  String name;
//
//    @Column(name = "LastName" ,length = 90)
//    private  String lastName;
//
//    @Column(name="email",unique = true,length = 100)
//    private String email;
//
//    public NewStudent( String name, String lastName,String email) {
//        this.name = name;
//        this.lastName = lastName;
//        this.email=email;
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
//
//public  class  Lab1Main{
//    public  static void  main(String[] args){
//        EntityManagerFactory emf=null;
//        EntityManager em=null;
//
//        try{
//            emf=Persistence.createEntityManagerFactory("labPU");
//            em=emf.createEntityManager();
//            System.out.println("Entity Manager Created Successfully");
//        }finally{
//            if(em!=null){
//                em.close();
//                System.out.println("Entity Manager closed");
//            }
//            if(emf!=null){
//                emf.close();
//                System.out.println("Entity Manager Factory Closed");
//            }
//        }
//    }
//
//
//}
