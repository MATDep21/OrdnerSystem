/**
 * @author Mattis Pallokat
 * @author Yacine Si-Mohammed
 * @version 1.0
 * OrderProcessor Klasse dient zur Verarbeitung der Bestellungen
 * und definiert die benötigte run()-Methode
 */
public class OrderProcessor extends Thread{
    private Order order;

    /**
     * Erstellt ein Objekt der Klasse OrderProcessor
     * @param o Objekt der Klasse {@link Order}
     */
    public OrderProcessor(Order o){
        this.order = o;
    }

    /**
     * Verarbeitet die Bestellung
     * @throws OrderProcessingException wird ausgelöst, falls eine Exception geworfen wird.
     */
   public void run() throws OrderProcessingException{
        try {
            int amount = order.getQuantity();
            order.changeStatus(Order.Status.PROCESSING);
            Thread.sleep(2000);
            order.getProduct().reduceStock(amount);
            order.changeStatus(Order.Status.COMPLETED);
        }
        catch (Exception e){
            order.changeStatus(Order.Status.FAILED);
            System.out.println("Status: " + order.getStatus() + ", Error: " + e.getMessage());
            throw new OrderProcessingException("Process experienced an Error: " + e.toString(), e);
        }
    }
}
