package entity;

import base.BaseTest;
import entity.Auction;
import entity.AuctionStatus;
import entity.Bid;
import entity.Property;
import entity.User;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.junit.Test;
import static org.junit.Assert.*;

public class BidTest extends BaseTest {
    
    @Test
    public void testPersistBid() {
        em.getTransaction().begin();
        
        User bidder = new User();
        bidder.setEmail("bidder_unique1@example.com");
        bidder.setPassword("password123");
        em.persist(bidder);
        
        User owner = new User();
        owner.setEmail("bid_owner_unique1@example.com"); 
        owner.setPassword("password123");
        em.persist(owner);
        
        Property property = new Property();
        property.setTitle("Bid Property");
        property.setClientEstimatedValue(new BigDecimal("300000.00"));
        property.setOwner(owner);
        em.persist(property);
        
        Auction auction = new Auction();
        auction.setStartDate(LocalDateTime.now());
        auction.setEndDate(LocalDateTime.now().plusDays(7));
        auction.setInitialPrice(new BigDecimal("250000.00"));
        auction.setStatus(AuctionStatus.OPEN);
        auction.setProperty(property);
        em.persist(auction);
        
        
        Bid bid = new Bid();
        bid.setAmount(new BigDecimal("260000.00"));
        bid.setPlacedAt(LocalDateTime.now());
        bid.setBidder(bidder);
        bid.setAuction(auction);
        
        em.persist(bid);
        em.getTransaction().commit();
        
        assertNotNull(bid.getId());
        assertEquals(new BigDecimal("260000.00"), bid.getAmount());
        assertEquals(bidder.getId(), bid.getBidder().getId());
    }
    
    @Test
    public void testFindBidById() {
        em.getTransaction().begin();
        
        User bidder = new User();
        bidder.setEmail("findbidder_unique1@example.com"); 
        bidder.setPassword("password123");
        em.persist(bidder);
        
        User owner = new User();
        owner.setEmail("findowner_unique1@example.com"); 
        owner.setPassword("password123");
        em.persist(owner);
        
        Property property = new Property();
        property.setTitle("Find Bid Property");
        property.setClientEstimatedValue(new BigDecimal("400000.00"));
        property.setOwner(owner);
        em.persist(property);
        
        Auction auction = new Auction();
        auction.setStartDate(LocalDateTime.now());
        auction.setEndDate(LocalDateTime.now().plusDays(5));
        auction.setInitialPrice(new BigDecimal("350000.00"));
        auction.setStatus(AuctionStatus.OPEN);
        auction.setProperty(property);
        em.persist(auction);
        
        Bid bid = new Bid();
        bid.setAmount(new BigDecimal("360000.00"));
        bid.setPlacedAt(LocalDateTime.now());
        bid.setBidder(bidder);
        bid.setAuction(auction);
        em.persist(bid);
        
        em.getTransaction().commit();
        
        Bid found = em.find(Bid.class, bid.getId());
        
        assertNotNull(found);
        assertEquals(bid.getAmount(), found.getAmount());
        assertEquals(bidder.getId(), found.getBidder().getId());
        assertEquals(auction.getId(), found.getAuction().getId());
    }
}