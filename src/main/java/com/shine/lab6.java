package com.shine;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.sql.SQLException;

public class lab6 {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("labPU");

        //transient and managed
        long id;
        try(EntityManager em=emf.createEntityManager()){

            em.getTransaction().begin();
            Students s1=new Students("Eram","Khan","eram@786gmail.com");
            em.persist(s1);
            em.getTransaction().commit();
            id=s1.getId();
        }

        //
        Students detachedCopy;
        try(EntityManager em=emf.createEntityManager()){
            em.getTransaction().begin();
            Students s1=em.find(Students.class,id);
            em.getTransaction().commit();
            detachedCopy=s1;
        }
        //Merge
        detachedCopy.setEmail("eram786@gmail.com");
        try (EntityManager em= emf.createEntityManager()){
            em.getTransaction().begin();
            em.merge(detachedCopy);
            em.getTransaction().commit();
        }

        //Verify

        try(EntityManager em=emf.createEntityManager()){
            Students s=em.find(Students.class,id);
            System.out.println(s);

        }

        emf.close();
    }
}
