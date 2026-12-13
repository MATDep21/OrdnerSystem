public class Order {
    private int orderid;
    private Product product;
    private int quantity;
    public enum Status {NEW, PROCESSING, COMPLETED, FAILED};
    private Status status = Status.NEW;

    public Order(int orderid, Product product, int quantity) {
        this.orderid = orderid;
        this.product = product;
        this.quantity = quantity;
    }

    public double FullPrice(){
        return product.getPrice() * quantity;
    }
    public void changeStatus(Status status1){
       if(status != status1){
           status = status1;
       }else {
           System.out.println("Der übergebene Status ist schon aktiv!");
       }
    }
    public Product getProduct() {
        return product;
    }
    public int getQuantity() {
        return quantity;
    }
    public Status getStatus() {
        return status;
    }
    public int getId(){return orderid;}
}

