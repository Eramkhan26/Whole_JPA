package com.shine;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class StudentCrudOpeartion {
    EntityManagerFactory emf= Persistence.createEntityManagerFactory("labPU");

    public NewStudent insertData(String name, String email){
        EntityManager em=emf.createEntityManager();
        em.getTransaction().begin();
        NewStudent s1=new NewStudent(name,email);
        em.persist(s1);
        em.getTransaction().commit();
        em.close();
        return  s1;
    }

    public NewStudent findById(int id){
        EntityManager em=emf.createEntityManager();
        em.getTransaction().begin();
        NewStudent s1=em.find(NewStudent.class , id);
        if(s1!=null){
            em.getTransaction().commit();
            em.close();
            return  s1;
        }else{
            System.out.println("Student not present");
            em.close();
            return  null;
        }
    }

    public void updateStudent(int id , String email){
        EntityManager em=emf.createEntityManager();
        em.getTransaction().begin();
        NewStudent s1=em.find(NewStudent.class , id);
        if(s1!=null){
            s1.setEmail(email);
        }else{
            System.out.println("Student not found");
        }
        em.getTransaction().commit();
        em.close();
    }

    public void removeStudent(int id){
        EntityManager em=emf.createEntityManager();
        em.getTransaction().begin();
        NewStudent s1=em.find(NewStudent.class , id);
        if(s1!=null){
            em.remove(s1);
        }
        else{
            System.out.println("Student not found");
        }
        em.getTransaction().commit();
        em.close();
    }

    public static void main(String[] args) {
        StudentCrudOpeartion service=new StudentCrudOpeartion();
        NewStudent s1= service.insertData("Eram","eram@gmail.com");
        NewStudent s2= service.insertData("khan","khan@gmail.com");
        NewStudent s3=service.insertData("muda","muda@gmail.com");

        NewStudent service1Output=service.findById(s1.getId());



    }
}
