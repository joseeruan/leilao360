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
import entity.Client;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.Test;
import static org.junit.Assert.*;

public class ClientTest extends BaseTest {
    
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("leilao360PU");
    private EntityManager em = emf.createEntityManager();
    
    @Test
    public void testPersistClient() {
        em.getTransaction().begin();
        
        Client client = new Client();
        client.setEmail("client@example.com");
        client.setPassword("password123");
        client.setCpf("123.456.789-00");
        
        em.persist(client);
        em.getTransaction().commit();
        
        assertNotNull(client.getId());
        assertEquals("client@example.com", client.getEmail());
        assertEquals("123.456.789-00", client.getCpf());
    }
    
    @Test
    public void testFindClientById() {
        em.getTransaction().begin();
        
        Client client = new Client();
        client.setEmail("findclient@example.com");
        client.setPassword("password123");
        client.setCpf("987.654.321-00");
        em.persist(client);
        
        em.getTransaction().commit();
        
        Client found = em.find(Client.class, client.getId());
        
        assertNotNull(found);
        assertEquals(client.getEmail(), found.getEmail());
        assertEquals(client.getCpf(), found.getCpf());
    }
    
    @Test
    public void testClientInheritance() {
        em.getTransaction().begin();
        
        Client client = new Client();
        client.setEmail("inheritance@example.com");
        client.setPassword("password123");
        client.setCpf("111.222.333-44");
        em.persist(client);
        
        em.getTransaction().commit();
        
        User foundAsUser = em.find(User.class, client.getId());
        assertNotNull(foundAsUser);
        assertEquals(client.getEmail(), foundAsUser.getEmail());
        
        Client foundAsClient = em.find(Client.class, client.getId());
        assertNotNull(foundAsClient);
        assertEquals(client.getCpf(), foundAsClient.getCpf());
    }
}