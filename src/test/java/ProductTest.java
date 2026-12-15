import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Mattis Pallokat
 * @author Yacine Si-Mohammed
 * @version 1.0
 * Testet die Methoden und Exception der Klasse {@link Product}
 */
public class ProductTest {
    Product product;

    /**
     * Initialisiert das {@link Product} vor jedem Test
     */
    @BeforeEach
    void reset(){
        product = new Product(2,"SSD",89,500);
    }

    /**
     * Testet, ob die Methode den gewollten Bestand reduziert
     */
    @Test
    void testReduceStock(){
        System.out.println("testReduceStock():");
        System.out.println(product.getStockQuantity());

        product.reduceStock(50);

        System.out.println(product.getStockQuantity());

        assertEquals(450, product.getStockQuantity());
        product.reduceStock(450);

        System.out.println(product.getStockQuantity());

        assertEquals(0,product.getStockQuantity());
    }

    /**
     * Testet ob die {@link OutOfStockException} geworfen wird
     */
    @Test
    void testOutOfStockException(){
        System.out.println("testOutOfStockException():" + "\n" + product.getStockQuantity());
        Exception e = assertThrows(OutOfStockException.class,() -> product.reduceStock(1000));
        System.out.println(e.toString() + "\n" + product.getStockQuantity());
    }
}
