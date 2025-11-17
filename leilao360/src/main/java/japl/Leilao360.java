package japl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import entity.Property;
import entity.User;
import java.math.BigDecimal;

/**
 *
 * @author joser
 * 
 */
public class Leilao360 {

    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        EntityManager em = null;
        EntityTransaction tx = null;

        try {
            // Usar o nome correto da persistence unit do seu persistence.xml
            emf = Persistence.createEntityManagerFactory("leilao360PU");
            em = emf.createEntityManager();
            tx = em.getTransaction();

            tx.begin();

            // Criar e persistir o usuário
            User user = createUser();
            em.persist(user);
            
            // Criar e persistir a propriedade
            Property property = createProperty(user);
            em.persist(property);

            tx.commit();

            System.out.println("Usuário e propriedade salvos com sucesso!");
            System.out.println("ID do usuário: " + user.getId());
            System.out.println("ID da propriedade: " + property.getId());

        } catch (RuntimeException ex) {
            ex.printStackTrace();
            if (tx != null && tx.isActive()) {
                tx.rollback();
                System.out.println("Transação revertida devido a erro");
            }
        } finally {
            if (em != null) {
                em.close();
            }
            if (emf != null) {
                emf.close();
            }
        }
    }

    private static User createUser() {
        User user = new User();
        user.setEmail("jose@example.com");
        user.setPassword("12345");
        return user;
    }

    private static Property createProperty(User owner) {
        Property property = new Property();
        property.setTitle("Casa de praia");
        property.setDescription("Casa bonita na praia");
        property.setClientEstimatedValue(new BigDecimal("500000.00")); 
        property.setOwner(owner);
        return property;
    }
}