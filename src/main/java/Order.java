public class Order {
    private int orderid;
    private Product product;
    private int quantity;
    public enum Status {NEW, PROCESSING, COMPLETED, FAILED};
    private Status status;

    public Order(int orderid, Product product, int quantity, Status status) {
        this.orderid = orderid;
        this.product = product;
        this.quantity = quantity;
        this.status = status;
    }
    //ii. Methode zum Berechnen des Gesamtpreises
    public int FullPrice(){
        return product.getPrice() * quantity;
    }
    // Methoden zur Statusänderung aka dem enum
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
}

