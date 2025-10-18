package web.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import org.springframework.transaction.annotation.Transactional;
//import javax.transaction.Transactional;
import web.model.User;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {
    //private EntityManagerFactory emFactory;
    @PersistenceContext
    private EntityManager em;

    /*@Autowired
    public UserDaoImpl(EntityManagerFactory emFactory) {
        this.emFactory = emFactory;
    }*/

    @Transactional
    @Override
    public void add(User user) {
        /*EntityManager em = emFactory.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(user);
        tx.commit();
        em.close();*/
        em.persist(user);
    }

    @Transactional
    @Override
    public void update(User user) {
        /*EntityManager em = emFactory.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.merge(user);
        tx.commit();
        em.close();*/
        em.merge(user);
    }

    @Transactional
    @Override
    public void delete(User user) {
        /*EntityManager em = emFactory.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.remove(em.contains(user) ? user : em.merge(user));
        tx.commit();
        em.close();*/
        em.remove(em.contains(user) ? user : em.merge(user));
    }

    @Transactional
    @Override
    public List<User> getAll() {
        //EntityManager em = emFactory.createEntityManager();
        try {
            Query query = em.createQuery("select u from User u", User.class);
            return query.getResultList();
        } catch (Exception e) {
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }

    @Transactional
    @Override
    public User getUserById(Integer id) {
        /*EntityManager em = emFactory.createEntityManager();
        User user = null;
        try {
            TypedQuery<User> query = em.createQuery("select u from User u where u.id = :id", User.class);
            query.setParameter("id", id);
            List<User> list = query.getResultList();
            if (!list.isEmpty()) {
                user = list.get(0);
            }
        } catch (Exception e) {
            //
        } finally {
            em.close();
        }
        return user;*/
        return em.find(User.class, id);
    }
}
