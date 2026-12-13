import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderProcessorTest {

    Product wasser;
    Order order1;
    OrderProcessor op1;

    @BeforeEach
    void reset(){
        wasser = new Product(820,"Wasser",20,5000);
        order1 = new Order(1,wasser,4000);
        op1 = new OrderProcessor(order1);
    }

    @Test
    void testProcessOrder(){
       System.out.println(wasser.getStockQuantity());
       op1.run();
       assertEquals(Order.Status.COMPLETED,order1.getStatus());
        System.out.println(wasser.getStockQuantity());
    }

    @Test
    void TestMultiAuftragsverarbeitung() throws InterruptedException {
        Product Stift = new Product(1,"Stift", 3.99, 500);
        Product Laptop = new Product(3,"Laptop", 299.99, 200);
        Order order1 = new Order(1, Stift, 45);
        Order order2 = new Order(2, Stift, 30);
        Order order3 = new Order(3, Laptop, 15);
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
        assertEquals(Order.Status.COMPLETED,order2.getStatus());
        assertEquals(Order.Status.COMPLETED,order3.getStatus());
        assertEquals(425, order1.getProduct().getStockQuantity());
        assertEquals(185, order3.getProduct().getStockQuantity());
    }
    @Test
    void TestReduceStock() throws InterruptedException {
        Product Stift = new Product(1,"Stift", 3.99, 30);
        Order order1 = new Order(1, Stift, 31);
        OrderProcessor OrderProcessor1 = new OrderProcessor(order1);
        OrderProcessor1.start();
        OrderProcessor1.join();
        assertEquals(Order.Status.FAILED, order1.getStatus());
        //assertThrows(OutOfStockException.class,);
    }
}