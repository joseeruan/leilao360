package base;

import org.dbunit.IDatabaseTester;
import org.dbunit.JdbcDatabaseTester;
import org.dbunit.dataset.IDataSet;
import org.dbunit.dataset.xml.FlatXmlDataSetBuilder;
import org.dbunit.operation.DatabaseOperation;
import org.junit.After;
import org.junit.Before;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.io.InputStream;
import java.sql.Connection;
import java.util.concurrent.atomic.AtomicLong;

public class BaseTest {
    protected static EntityManagerFactory emf;
    protected EntityManager em;
    protected static IDatabaseTester databaseTester;
    private static final AtomicLong emailCounter = new AtomicLong(1);

    @Before
    public void setUp() throws Exception {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory("leilao360PU");
        }
        
        em = emf.createEntityManager();
       
        setupDBUnit();
    }

    @After
    public void tearDown() throws Exception {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
    
 private void setupDBUnit() throws Exception {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("leilao360PU");
    EntityManager em = emf.createEntityManager();
    
    Connection connection = em.unwrap(Connection.class);
    
    databaseTester = new JdbcDatabaseTester(
        "org.apache.derby.jdbc.EmbeddedDriver",
        "jdbc:derby:memory:exemplo_01",
        "app",
        "app"
    );
    
    loadInitialDataset();
}
    
    private void loadInitialDataset() {
        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream("test-dataset.xml");
            
            if (inputStream != null) {
                IDataSet dataSet = new FlatXmlDataSetBuilder().build(inputStream);
                databaseTester.setDataSet(dataSet);
                databaseTester.setSetUpOperation(DatabaseOperation.CLEAN_INSERT);
                databaseTester.onSetup();
                System.out.println("Dataset carregado com sucesso");
            }
        } catch (Exception e) {
            System.out.println("Dataset não carregado: " + e.getMessage());
        }
    }
    
    public static void closeEntityManagerFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}