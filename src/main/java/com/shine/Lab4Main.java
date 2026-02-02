package com.shine;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import com.shine.Students; // Ensure this matches your Students class package
import com.shine.Course;   // Ensure this matches your Course class package

public class Lab4Main {

    public static void main(String[] args) {
        // "labPU" must match the name in your persistence.xml file
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("labPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // 1. Create Data (Using 'Students' as per your previous error log)
            Students s = new Students("Ravi", "Kumar", "ravi.kumar@example.com");
            Course c1 = new Course("JPA Fundamentals");
            Course c2 = new Course("Spring Data JPA");

            // 2. Link them using the helper method inside Students class
            s.addCourse(c1);
            s.addCourse(c2);

            // 3. Persist (Cascade.ALL in Students will save courses too)
            em.persist(s);
            em.getTransaction().commit();

            // 4. Clear context to force a fresh database fetch
            em.clear();

            // 5. Fetch and Verify
            Students found = em.find(Students.class, s.getId());

            System.out.println("\n--- Fetched Data ---");
            // Fixed the typo here: changed "Students" +: " to "Student: "
            System.out.println("Student: " + found);
            System.out.println("Courses enrolled:");

            if (found != null && found.getCourses() != null) {
                found.getCourses().forEach(c -> System.out.println(" >> " + c.getTitle()));
            }

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}