public class Product {
    private int id;
    private String name;
    private int price;
    private int stockQuantity;

    public Product(int id, String name, int price, int stockQuantity){
    this.id = id;
    this.name = name;
    this.price = price;
    this.stockQuantity = stockQuantity;
    }
    public void reduceStock(int amount){
        if(stockQuantity-amount <= 0){
            throw new OutOfStockException("Nicht genug Bestand");
        }else{
            stockQuantity = stockQuantity - amount;
        }
    }
    public int getPrice(){
        return price;
    }
    public int getStockQuantity(){
        return stockQuantity;
    }
}

// reduceStock(int amount) die eine OutOfStockException wirft, wenn nicht genug Lagerbestand