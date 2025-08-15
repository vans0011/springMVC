package org.springmvc.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springmvc.model.User;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import java.util.Collections;
import java.util.List;


@Repository
public class UserDAOimpl implements UserDAO {
   private final EntityManagerFactory entityManagerFactory;
   @Autowired
   public UserDAOimpl(EntityManagerFactory entityManagerFactory){
       this.entityManagerFactory =entityManagerFactory;
   }

    @Override
    public void createUser(User u) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(u);
            entityManager.getTransaction().commit();
        }catch (Exception e){
            System.out.println("saveUser errror");
            e.printStackTrace();
            entityManager.getTransaction().rollback();
        }finally {
            entityManager.close();
        }
    }

    @Override
    public User readUser(int id) {
       EntityManager entityManager = entityManagerFactory.createEntityManager();
       entityManager.getTransaction().begin();
       Query query = entityManager.createQuery("select r from User r where id = :id");
       query.setParameter("id", id);
       User temp = (User) query.getSingleResult();
       entityManager.getTransaction().commit();

       return temp;
    }

    @Override
    public void deleteUser(int id) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            entityManager.getTransaction().begin();
            Query query = entityManager.createQuery("delete from User where id = :id" );
            query.setParameter("id", id);
            query.executeUpdate();
            entityManager.getTransaction().commit();
        }catch (Exception e){
            System.out.println("geleteUsers errror");
            e.printStackTrace();
            entityManager.getTransaction().rollback();
        }finally {
            entityManager.close();
        }
    }

    @Override
    public void updateUser(User u) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            entityManager.merge(u);
            entityManager.getTransaction().commit();
        }catch (Exception e){
            System.out.println("saveUser errror");
            e.printStackTrace();
            entityManager.getTransaction().rollback();
        }finally {
            entityManager.close();
        }
    }

    @Override
    public List<User> getUsers() {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        try {
            entityManager.getTransaction().begin();
            Query query = entityManager.createQuery("select r from User r");
            List<User> users = query.getResultList();
            entityManager.getTransaction().commit();
            return users;
        }catch (Exception e){
            System.out.println("getUsers errror");
            e.printStackTrace();
            entityManager.getTransaction().rollback();
            return Collections.emptyList();
        }finally {
            entityManager.close();
        }

    }
}
