package entity;

import base.BaseTest;
import org.junit.Test;
import static org.junit.Assert.*;

public class UserTest extends BaseTest {
    @Test
    public void testPersistUser() {
        User user = new User();
        user.setEmail("test@example.com");
        user.setPassword("password123");
        user.setProfilePicture(new byte[]{1, 2, 3, 4});
        
        em.persist(user);
        em.flush();

        assertNotNull(user.getId());
        assertEquals("test@example.com", user.getEmail());
    }
    
    @Test
    public void testFindUserById() {
        User found = em.find(User.class, 1L);

        assertNotNull(found);
        assertEquals("joao@teste.com", found.getEmail());
        assertEquals(2, found.getProperties().size());
    }
}