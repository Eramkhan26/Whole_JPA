//
//package com.shine;
//
//import jakarta.persistence.*;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class StudentCrudService {
//    EntityManagerFactory emf = Persistence.createEntityManagerFactory("labPU");
//
//    public Student insert(String firstName, String lastName, String email) {
//        EntityManager em = emf.createEntityManager();
//        em.getTransaction().begin();
//        Student S1 = new Student(firstName, lastName, email);
//        em.persist(S1);
//        em.getTransaction().commit();
//        em.close();
//        return  S1;
//    }
//
//    public Student findById(int id) {
//        EntityManager em = emf.createEntityManager();
////        em.getTransaction().begin();
//        Student s1 = em.find(Student.class, id);
//        em.close();
//        return s1;
//    }
//
//    public Student update(Student s) {
//        EntityManager em = emf.createEntityManager();
//        em.getTransaction().begin();
//        Student s1 = em.merge(s);
//        em.getTransaction().commit();
//        em.close();
//        return  s1;
//    }
//
//    public void delete(int id) {
//        EntityManager em = emf.createEntityManager();
//        em.getTransaction().begin();
//        Student s1 = em.find(Student.class, id);
//        if(s1==null){
//            System.out.println("No student found with id = " + id);
//        }
//        if (s1 != null) {
//            em.remove(s1);
//        }
//        em.getTransaction().commit();
//        em.close();
//    }
//
//
//    public List<Student> findByLastName(String lastName){
//        EntityManager em=emf.createEntityManager();
//        try{
//            return  em.createQuery(
//                    "Select s from Student s where s.lastName=:ln",Student.class)
//                    .setParameter("ln",lastName)
//                    .getResultList();
//        }
//        finally {
//            em.close();
//        }
//    }
//
//
//    public static void main(String[] args) {
//        StudentCrudService service = new StudentCrudService();
//        Student s1=service.insert("Eram", "Khan", "eram26786@gmail.com");
//        Student s2= service.insert("Sana", "Khan", "sana87765@gmail.com");
//        Student found=service.findById(s2.getId());
//
//        found.setLastName("khan");
//        found.setName("Muda");
//        found.setEmail("muda@gmail.com");
//        service.update(found);
//
//
//        Student found1=service.findById(s1.getId());
//        service.delete(found1.getId());
//
//        List<Student> singhList = service.findByLastName("Khan");
////        singhList.forEach(System.out::println);
//        singhList.forEach(item -> System.out.println(item));
//
//
//
//    }
//
//    @Entity
//    @Table(name = "courses")
//    public static class Course {
//
//        @Id
//        @GeneratedValue(strategy = GenerationType.IDENTITY)
//        private Long id;
//
//        @Column(nullable = false, length = 100)
//        private String title;
//
//        @ManyToOne(fetch = FetchType.LAZY)
//        @JoinColumn(name = "student_id")
//        private Student student;
//
//        public Course() {}
//
//        public Course(String title) {
//            this.title = title;
//        }
//
//        public Long getId() { return id; }
//        public String getTitle() { return title; }
//        public void setTitle(String title) { this.title = title; }
//        public Student getStudent() { return student; }
//        public void setStudent(Student student) { this.student = student; }
//
//        @Override
//        public String toString() {
//            return "Course [id=" + id + ", title=" + title + "]";
//        }
//    }
//
//    public static class Lab4Main {
//
//        public static void main(String[] args) {
//            EntityManagerFactory emf = Persistence.createEntityManagerFactory("labPU");
//            EntityManager em = emf.createEntityManager();
//
//            try {
//                em.getTransaction().begin();
//
//                // 1. Create Data
//                Student s = new Student("Ravi", "Kumar", "ravi.kumar@example.com");
//                Course c1 = new Course("JPA Fundamentals");
//                Course c2 = new Course("Spring Data JPA");
//
//                // 2. Link them using the helper method
//                s.addCourse(c1);
//                s.addCourse(c2);
//
//                // 3. Persist (Cascade.ALL handles the courses automatically)
//                em.persist(s);
//                em.getTransaction().commit();
//
//                // 4. Clear context to prove we are fetching from DB, not memory
//                em.clear();
//
//                // 5. Fetch and Verify
//                Student found = em.find(Student.class, s.getId());
//                System.out.println("\n--- Fetched Data ---");
//                System.out.println("Student: " + found);
//                System.out.println("Courses enrolled:");
//                found.getCourses().forEach(c -> System.out.println(" >> " + c.getTitle()));
//
//            } catch (Exception e) {
//                if (em.getTransaction().isActive()) em.getTransaction().rollback();
//                e.printStackTrace();
//            } finally {
//                em.close();
//                emf.close();
//            }
//        }
//    }
//
//    @Entity
//    @Table(name = "students")
//    public static class Student {
//
//        @Id
//        @GeneratedValue(strategy = GenerationType.IDENTITY)
//        private Long id;
//
//        private String firstName;
//        private String lastName;
//        private String email;
//
//        @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
//        private List<Course> courses = new ArrayList<>();
//
//        public Student() {}
//
//        public Student(String firstName, String lastName, String email) {
//            this.firstName = firstName;
//            this.lastName = lastName;
//            this.email = email;
//        }
//
//        public void addCourse(Course course) {
//            courses.add(course);
//            course.setStudent(this);
//        }
//
//        public Long getId() { return id; }
//        public String getFirstName() { return firstName; }
//        public String getLastName() { return lastName; }
//        public String getEmail() { return email; }
//        public List<Course> getCourses() { return courses; }
//
//        @Override
//        public String toString() {
//            return "Student [id=" + id + ", name=" + firstName + " " + lastName + "]";
//        }
//    }
//}