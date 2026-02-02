//package com.shine;
//
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name="Apprentices")
//class DataTable{
//     @Id
//    @GeneratedValue(strategy= GenerationType.AUTO)
//    private int id;
//     @Column(name="Name" , nullable=false ,length = 60,updatable = false)
//     private String name;
//
//     @Column(name="Marks" , nullable = false)
//    private double marks;
//
//     @Column(name = "Ranks",unique = true)
//
//    private  int rank;
//
//    public DataTable(String name, double marks, int rank) {
//        this.name = name;
//        this.marks = marks;
//        this.rank = rank;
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
//    public double getMarks() {
//        return marks;
//    }
//
//    public void setMarks(double marks) {
//        this.marks = marks;
//    }
//
//    public int getRank() {
//        return rank;
//    }
//
//    public void setRank(int rank) {
//        this.rank = rank;
//    }
//}
//
//public class JPASample {
////    <persistence-unit name="labPU" transaction-type="RESOURCE_LOCAL">
//    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("labPU");
//
//    public void  insert(String name, double marks,int rank){
//        EntityManager em=emf.createEntityManager();
//        em.getTransaction().begin();
//        DataTable data=new DataTable(name, marks, rank);
//        em.persist(data);
//        em.getTransaction().commit();
//        em.close();
//    }
//
//    //Read
//    public DataTable getById(int id){
//        EntityManager em=emf.createEntityManager();
//        DataTable data=em.find(DataTable.class,id);
//        em.close();
//        return data;
//
//
//    }
//
//    //Update
//    public  void updateMarks(int id , double newMarks){
//        EntityManager em=emf.createEntityManager();
//        em.getTransaction().begin();
//
//        DataTable data=em.find(DataTable.class , id);
//        if(data!=null){
//            data.setMarks(newMarks);
//        }
//
//        em.getTransaction().commit();
//        em.close();
//    }
//
//    //Delete
//    public  void delete(int id){
//        EntityManager em=emf.createEntityManager();
//        em.getTransaction().begin();
//
//        DataTable data=em.find(DataTable.class,id);
//        if(data!=null){
//            em.remove(data);
//        }
//
//        em.getTransaction().commit();
//        em.close();
//    }
//
//
//    public static void main(String[] arg){
//        JPASample dao=new JPASample();
//        //Create
//        dao.insert("Eram",92.5,1);
//
//        //Read
//        DataTable d=dao.getById(1);
//        System.out.println(d);
//
//        //Update
//        dao.updateMarks(1,95.0);
//
//        //Delete
//
//        dao.delete(1);
//
//        emf.close();
//    }
//}
