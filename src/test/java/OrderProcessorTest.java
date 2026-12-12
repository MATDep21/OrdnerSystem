import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class OrderProcessorTest {

    @Test
    void TestAuftragsverarbeitung() throws InterruptedException {
        Product Stift = new Product(1,"Stift", 5, 500);
        Order order1 = new Order(1, Stift, 45, Order.Status.NEW);
        OrderProcessor OrderProcessor1 = new OrderProcessor(order1);
        OrderProcessor1.start();
        try {
            Thread.sleep(2010);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertEquals(Order.Status.COMPLETED,order1.getStatus());
        assertEquals(455, order1.getProduct().getStockQuantity());
    }
    @Test
    void TestMultiAuftragsverarbeitung() throws InterruptedException {
        Product Stift = new Product(1,"Stift", 5, 500);
        Product SSD = new Product(2,"SSD",89,300);
        Product Laptop = new Product(3,"Laptop", 399, 200);
        Order order1 = new Order(1, Stift, 45, Order.Status.NEW);
        Order order2 = new Order(2, SSD, 30, Order.Status.NEW);
        Order order3 = new Order(3, Laptop, 15, Order.Status.NEW);
        OrderProcessor OrderProcessor1 = new OrderProcessor(order1);
        OrderProcessor OrderProcessor2 = new OrderProcessor(order2);
        OrderProcessor OrderProcessor3 = new OrderProcessor(order3);
        OrderProcessor1.start();
        OrderProcessor2.start();
        OrderProcessor3.start();
        try {
            Thread.sleep(2010);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertEquals(Order.Status.COMPLETED,order1.getStatus());
        assertEquals(455, order1.getProduct().getStockQuantity());
        assertEquals(Order.Status.COMPLETED,order2.getStatus());
        assertEquals(270, order2.getProduct().getStockQuantity());
        assertEquals(Order.Status.COMPLETED,order3.getStatus());
        assertEquals(185, order3.getProduct().getStockQuantity());
    }
    @Test
    void TestReduceStock() throws InterruptedException {
        Product Stift = new Product(1,"Stift", 5, 30);
        Order order1 = new Order(1, Stift, 31, Order.Status.NEW);
        OrderProcessor OrderProcessor1 = new OrderProcessor(order1);
        OrderProcessor1.start();
        try {
            Thread.sleep(2010);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        assertEquals(Order.Status.FAILED, order1.getStatus());
        //assertThrows(OutOfStockException.class,);
    }
}

/*
Wenn die Exceptions geworfen werden, dann brechen die tests ab. bzw nur der eine thread.
das warten ist dafür da, das der Thread durch arbeiten kann und den status ändern kann
 */