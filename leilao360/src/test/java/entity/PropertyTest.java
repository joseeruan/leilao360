package entity;

import base.BaseTest;
import entity.Property;
import entity.User;
import java.math.BigDecimal;
import org.junit.Test;
import static org.junit.Assert.*;

public class PropertyTest extends BaseTest {
    
    @Test
    public void testPersistProperty() {
        em.getTransaction().begin();
        
        User owner = new User();
        owner.setEmail("propertyowner_unique1@example.com"); 
        owner.setPassword("password123");
        em.persist(owner);
        
        Property property = new Property();
        property.setTitle("Beautiful House");
        property.setDescription("A beautiful house with garden");
        property.setClientEstimatedValue(new BigDecimal("500000.00"));
        property.setOwner(owner);
        
        em.persist(property);
        em.getTransaction().commit();
        
        assertNotNull(property.getId());
        assertEquals("Beautiful House", property.getTitle());
    }
    
    @Test
    public void testFindPropertyById() {
        em.getTransaction().begin();
        
        User owner = new User();
        owner.setEmail("propertyowner_unique2@example.com"); 
        owner.setPassword("password123");
        em.persist(owner);
        
        Property property = new Property();
        property.setTitle("Test Property");
        property.setClientEstimatedValue(new BigDecimal("300000.00"));
        property.setOwner(owner);
        em.persist(property);
        
        em.getTransaction().commit();
        
        Property found = em.find(Property.class, property.getId());
        
        assertNotNull(found);
        assertEquals(property.getTitle(), found.getTitle());
        assertEquals(owner.getId(), found.getOwner().getId());
    }
}