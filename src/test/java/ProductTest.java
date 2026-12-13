import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class ProductTest {

    Product product;

    @BeforeEach
    void reset(){
        product = new Product(2,"SSD",89,500);
    }
    @Test
    void testReduceStock(){
        System.out.println(product.getStockQuantity());
        product.reduceStock(50);
        System.out.println(product.getStockQuantity());
        assertEquals(450, product.getStockQuantity());
    }
    @Test
    void testOutOfStockException(){
        Exception e = assertThrows(OutOfStockException.class,() -> product.reduceStock(1000));
        System.out.println(e.getMessage());
    }
}
