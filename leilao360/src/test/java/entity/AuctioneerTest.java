/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author joser
 */
import base.BaseTest;
import entity.Auctioneer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.Test;
import static org.junit.Assert.*;

public class AuctioneerTest extends BaseTest {
    
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("leilao360PU");
    private EntityManager em = emf.createEntityManager();
    
    @Test
    public void testPersistAuctioneer() {
        em.getTransaction().begin();
        
        Auctioneer auctioneer = new Auctioneer();
        auctioneer.setEmail("auctioneer@example.com");
        auctioneer.setPassword("password123");
        auctioneer.setCreci("12345-F");
        
        em.persist(auctioneer);
        em.getTransaction().commit();
        
        assertNotNull(auctioneer.getId());
        assertEquals("auctioneer@example.com", auctioneer.getEmail());
        assertEquals("12345-F", auctioneer.getCreci());
    }
    
    @Test
    public void testFindAuctioneerById() {
        em.getTransaction().begin();
        
        Auctioneer auctioneer = new Auctioneer();
        auctioneer.setEmail("findauctioneer@example.com");
        auctioneer.setPassword("password123");
        auctioneer.setCreci("54321-A");
        em.persist(auctioneer);
        
        em.getTransaction().commit();
        
        Auctioneer found = em.find(Auctioneer.class, auctioneer.getId());
        
        assertNotNull(found);
        assertEquals(auctioneer.getEmail(), found.getEmail());
        assertEquals(auctioneer.getCreci(), found.getCreci());
    }
    
    @Test
    public void testAuctioneerInheritance() {
        em.getTransaction().begin();
        
        Auctioneer auctioneer = new Auctioneer();
        auctioneer.setEmail("auctioneer_inheritance@example.com");
        auctioneer.setPassword("password123");
        auctioneer.setCreci("99999-Z");
        em.persist(auctioneer);
        
        em.getTransaction().commit();
        
        // Busca como User (classe pai)
        User foundAsUser = em.find(User.class, auctioneer.getId());
        assertNotNull(foundAsUser);
        assertEquals(auctioneer.getEmail(), foundAsUser.getEmail());
        
        // Busca como Auctioneer (classe filha)
        Auctioneer foundAsAuctioneer = em.find(Auctioneer.class, auctioneer.getId());
        assertNotNull(foundAsAuctioneer);
        assertEquals(auctioneer.getCreci(), foundAsAuctioneer.getCreci());
    }
}