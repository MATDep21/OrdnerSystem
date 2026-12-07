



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
//iii. Methoden zur Statusänderung
    public void changeStatus(Status status){

    }


}

