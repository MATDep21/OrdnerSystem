import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderProcessorTest{

    Product wasser;
    Order order1;
    Order order2;
    Order order3;
    Order order4;
    OrderProcessor op1;
    OrderProcessor op2;
    OrderProcessor op3;
    OrderProcessor op4;

    @BeforeEach
    void reset(){
        wasser = new Product(820,"Wasser",2.35,5000);
        order1 = new Order(1,wasser,2300);
        order2 = new Order(2,wasser,1250);
        order3 = new Order(3,wasser,200);
        order4 = new Order(4,wasser,6000);
        op1 = new OrderProcessor(order1);
        op2 = new OrderProcessor(order2);
        op3 = new OrderProcessor(order3);
        op4 = new OrderProcessor(order4);
    }

    @Test
    void testProcessOrder(){
       System.out.println(wasser.getStockQuantity() + " " + order1.getStatus());
       op1.run();
       System.out.println(wasser.getStockQuantity() + " " + order1.getStatus());
       assertEquals(Order.Status.COMPLETED,order1.getStatus());
       assertEquals(2700,wasser.getStockQuantity());
    }

    @Test
    void testMultipleThreads() throws InterruptedException {
        op1.start(); op1.join();
        op2.start(); op2.join();
        op3.start(); op3.join();
        System.out.println("op1: " + order1.getStatus());
        System.out.println("op2: " + order2.getStatus());
        System.out.println("op3: " + order3.getStatus());
        assertEquals(Order.Status.COMPLETED,order1.getStatus());
        assertEquals(Order.Status.COMPLETED,order2.getStatus());
        assertEquals(Order.Status.COMPLETED,order3.getStatus());
        int sum = 5000 - order1.getQuantity() - order2.getQuantity() - order3.getQuantity();
        assertEquals(sum,wasser.getStockQuantity());
    }

    @Test
    void testException(){
        assertThrows(OrderProcessingException.class, () -> op4.run());
    }
}