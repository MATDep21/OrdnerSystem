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

    public double getTotalPrice(){
        return product.getPrice() * quantity;
    }
    public void changeStatus(Status s){
        if(s == null){
            throw new IllegalArgumentException("Status is not valid!");
        }
        else{
            status = s;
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

