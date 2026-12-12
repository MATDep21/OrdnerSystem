import org.junit.jupiter.api.Test;
import javax.swing.*;
import static org.junit.jupiter.api.Assertions.*;
public class ProductTest {

    @Test
    void ReduceStockTest(){
        Product Stift = new Product(1,"Stift", 5, 500);
        Stift.reduceStock(50);
        assertEquals(450, Stift.getStockQuantity());
    }
    @Test
    void OutOfStockExceptionTest(){
        Product SSD = new Product(2,"SSD",89,50);
        assertThrows(OutOfStockException.class,() -> SSD.reduceStock(75));
    }




}
