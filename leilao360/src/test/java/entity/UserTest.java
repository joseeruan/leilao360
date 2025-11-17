package entity;

import base.BaseTest;

import entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.Test;
import static org.junit.Assert.*;

public class UserTest extends BaseTest {
    
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("leilao360PU");
    private EntityManager em = emf.createEntityManager();
    
    @Test
    public void testPersistUser() {
        em.getTransaction().begin();
        
        User user = new User();
        user.setEmail("test@example.com");
        user.setPassword("password123");
        user.setProfilePicture(new byte[]{1, 2, 3, 4});
        
        em.persist(user);
        em.getTransaction().commit();
        
        assertNotNull(user.getId());
        assertEquals("test@example.com", user.getEmail());
    }
    
    @Test
    public void testFindUserById() {
        em.getTransaction().begin();
        User user = new User();
        user.setEmail("find@example.com");
        user.setPassword("password123");
        em.persist(user);
        em.getTransaction().commit();
        
        User found = em.find(User.class, user.getId());
        
        assertNotNull(found);
        assertEquals(user.getEmail(), found.getEmail());
    }
}