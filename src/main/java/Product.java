public class Product {
    private int id;
    private String name;
    private double price;
    private int stockQuantity;

    public Product(int id, String name, double price, int stockQuantity){
    this.id = id;
    this.name = name;
    this.price = price;
    this.stockQuantity = stockQuantity;
    }
    public synchronized void reduceStock(int amount){
        if(stockQuantity-amount <= 0){
            throw new OutOfStockException("Not enought in stock!");
        }else{
            stockQuantity = stockQuantity - amount;
        }
    }
    public double getPrice(){
        return price;
    }
    public int getStockQuantity(){
        return stockQuantity;
    }
    public String getName() {
        return name;
    }
}