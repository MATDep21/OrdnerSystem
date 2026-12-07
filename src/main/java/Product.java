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
        if(stockQuantity <= 0){
            throw new OutOfStockException("Nicht genug Bestand");
        }
    }
}

// reduceStock(int amount) die eine OutOfStockException wirft, wenn nicht genug Lagerbestand