package br.com.dao;

import br.com.classes.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class StudentDAO {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("Banco-PU");
    EntityManager em = emf.createEntityManager();
    
    //Register Student
    public void register(Student student){
        
        try {
            em.getTransaction().begin();
            em.persist(student);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally{
            em.close();
        }
    }
    
    //Delete Student
    public void delete(Student student){
        try {
            em.getTransaction().begin();
            em.remove(student);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }
}
