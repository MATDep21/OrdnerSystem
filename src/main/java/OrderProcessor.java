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
        }catch (Exception e){
                order.changeStatus(Order.Status.FAILED);
                System.out.println("Status: " + order.getStatus() + ", Error: " + e.getMessage());
                throw new OrderProcessingException("Process experienced an error!");
            }
    }
}