package entity;

import base.BaseTest;

import entity.Auction;
import entity.AuctionStatus;
import entity.Property;
import entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.junit.Test;
import static org.junit.Assert.*;

public class AuctionTest extends BaseTest {
    
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("leilao360PU");
    private EntityManager em = emf.createEntityManager();
    
    @Test
    public void testPersistAuction() {
        em.getTransaction().begin();
        
        User owner = new User();
        owner.setEmail("auctionowner@example.com");
        owner.setPassword("password123");
        em.persist(owner);
        
        Property property = new Property();
        property.setTitle("Auction Property");
        property.setClientEstimatedValue(new BigDecimal("400000.00"));
        property.setOwner(owner);
        em.persist(property);
        
        Auction auction = new Auction();
        auction.setStartDate(LocalDateTime.now());
        auction.setEndDate(LocalDateTime.now().plusDays(7));
        auction.setInitialPrice(new BigDecimal("350000.00"));
        auction.setStatus(AuctionStatus.OPEN);
        auction.setProperty(property);
        
        em.persist(auction);
        em.getTransaction().commit();
        
        assertNotNull(auction.getId());
        assertEquals(AuctionStatus.OPEN, auction.getStatus());
    }
    
    @Test
    public void testFindAuctionById() {
        em.getTransaction().begin();
        
        User owner = new User();
        owner.setEmail("findauction@example.com");
        owner.setPassword("password123");
        em.persist(owner);
        
        Property property = new Property();
        property.setTitle("Find Auction Property");
        property.setClientEstimatedValue(new BigDecimal("600000.00"));
        property.setOwner(owner);
        em.persist(property);
        
        Auction auction = new Auction();
        auction.setStartDate(LocalDateTime.now());
        auction.setEndDate(LocalDateTime.now().plusDays(5));
        auction.setInitialPrice(new BigDecimal("550000.00"));
        auction.setStatus(AuctionStatus.OPEN);
        auction.setProperty(property);
        em.persist(auction);
        
        em.getTransaction().commit();
        
        Auction found = em.find(Auction.class, auction.getId());
        
        assertNotNull(found);
        assertEquals(auction.getStatus(), found.getStatus());
        assertEquals(property.getId(), found.getProperty().getId());
    }
}
