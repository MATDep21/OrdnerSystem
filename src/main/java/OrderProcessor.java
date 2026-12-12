public class OrderProcessor extends Thread{
    private Order order;
    OrderProcessor(Order o){
        this.order = o;
    }

    @Override
    public void run() {
        try {
            order.changeStatus(Order.Status.PROCESSING);
            Thread.sleep(2000);
            order.getProduct().reduceStock(order.getQuantity());
            order.changeStatus(Order.Status.COMPLETED);

        } catch (InterruptedException e) {
            order.changeStatus(Order.Status.FAILED);
            System.out.println("Das verarbeiten der Bestellung: "+order+" ist Fehlgeschlagen");
            System.out.println(e);
        } catch (OutOfStockException e) {
            order.changeStatus(Order.Status.FAILED);
            System.out.println("Das Produkt: " +order.getProduct().getName()+" hat nicht genug Bestand");
            //System.out.println(e);
        } catch (Exception e) {
            order.changeStatus(Order.Status.FAILED);
            throw new RuntimeException(e);
        }
    }
}