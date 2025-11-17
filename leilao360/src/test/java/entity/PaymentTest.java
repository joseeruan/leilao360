package entity;

import base.BaseTest;
import entity.Auction;
import entity.AuctionStatus;
import entity.Payment;
import entity.PaymentStatus;
import entity.Property;
import entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.junit.Test;
import static org.junit.Assert.*;

public class PaymentTest extends BaseTest {
    
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("leilao360PU");
    private EntityManager em = emf.createEntityManager();
    
    @Test
    public void testPersistPayment() {
        em.getTransaction().begin();
        
        User winner = new User();
        winner.setEmail("winner@example.com");
        winner.setPassword("password123");
        em.persist(winner);
        
        User owner = new User();
        owner.setEmail("paymentowner@example.com");
        owner.setPassword("password123");
        em.persist(owner);
        
        Property property = new Property();
        property.setTitle("Payment Property");
        property.setClientEstimatedValue(new BigDecimal("500000.00"));
        property.setOwner(owner);
        em.persist(property);
        
        Auction auction = new Auction();
        auction.setStartDate(LocalDateTime.now().minusDays(7));
        auction.setEndDate(LocalDateTime.now().minusDays(1));
        auction.setInitialPrice(new BigDecimal("450000.00"));
        auction.setStatus(AuctionStatus.CLOSED);
        auction.setProperty(property);
        em.persist(auction);
        
        Payment payment = new Payment();
        payment.setAmount(new BigDecimal("480000.00"));
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStatus(PaymentStatus.PAID);
        payment.setWinner(winner);
        payment.setAuction(auction);
        
        em.persist(payment);
        em.getTransaction().commit();
        
        assertNotNull(payment.getId());
        assertEquals(PaymentStatus.PAID, payment.getStatus());
        assertEquals(winner.getId(), payment.getWinner().getId());
        assertEquals(auction.getId(), payment.getAuction().getId());
    }
    
    @Test
    public void testFindPaymentById() {
        em.getTransaction().begin();
        
        User winner = new User();
        winner.setEmail("findwinner@example.com");
        winner.setPassword("password123");
        em.persist(winner);
        
        User owner = new User();
        owner.setEmail("findpaymentowner@example.com");
        owner.setPassword("password123");
        em.persist(owner);
        
        Property property = new Property();
        property.setTitle("Find Payment Property");
        property.setClientEstimatedValue(new BigDecimal("600000.00"));
        property.setOwner(owner);
        em.persist(property);
        
        Auction auction = new Auction();
        auction.setStartDate(LocalDateTime.now().minusDays(10));
        auction.setEndDate(LocalDateTime.now().minusDays(3));
        auction.setInitialPrice(new BigDecimal("550000.00"));
        auction.setStatus(AuctionStatus.CLOSED);
        auction.setProperty(property);
        em.persist(auction);
        
        Payment payment = new Payment();
        payment.setAmount(new BigDecimal("580000.00"));
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStatus(PaymentStatus.PENDING);
        payment.setWinner(winner);
        payment.setAuction(auction);
        em.persist(payment);
        
        em.getTransaction().commit();
        
        Payment found = em.find(Payment.class, payment.getId());
        
        assertNotNull(found);
        assertEquals(payment.getStatus(), found.getStatus());
        assertEquals(winner.getId(), found.getWinner().getId());
        assertEquals(auction.getId(), found.getAuction().getId());
    }
       
}