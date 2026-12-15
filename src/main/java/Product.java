/**
 * @author Mattis Pallokat
 * @author Yacine Si-Mohammed
 * @version 1.0
 * Klasse definiert die nötigen Attribute
 * und Methoden die ein Produkt benötigt.
 */

public class Product {
    private int id;
    private String name;
    private double price;
    private int stockQuantity;

    /**
     * Erstellt ein Objekt der Klasse Product mit den folgenden Attributen:
     * @param id ID des Produktes
     * @param name Name des Produktes
     * @param price Preis des Produktes
     * @param stockQuantity Lagerbestand des Produktes
     * @throws IllegalArgumentException wird geworfen, wenn Attribute negativ oder Null sind.
     */
    public Product(int id, String name, double price, int stockQuantity) throws IllegalArgumentException{
        if(id <= 0 || name == null || price < 0 || stockQuantity < 0){
            throw new IllegalArgumentException("Values can't be negative or Null!");
        }
    this.id = id;
    this.name = name;
    this.price = price;
    this.stockQuantity = stockQuantity;
    }

    /**
     * Reduziert den Bestand des Produktes/Objekts
     * @param amount Zu reduzierender Menge
     * @throws OutOfStockException wird geworfen, wenn die zu reduzierende Menge größer ist als der existierende Bestand
     * @throws IllegalArgumentException wird geworfen falls amount kleiner gleich 0 ist
     */
    public synchronized void reduceStock(int amount)throws OutOfStockException, IllegalArgumentException{
        if(amount<= 0){
            throw new IllegalArgumentException("Negative Values or 0 are not allowed!");
        }
        if(stockQuantity < amount){
            throw new OutOfStockException("Not enough in stock!");
        }
        stockQuantity = stockQuantity - amount;
    }

    /**
     * Gibt den Preis des Produktes zurück
     * @return price
     */
    public double getPrice(){
        return price;
    }

    /**
     * Gibt den momentanen Bestand zurück
     * @return stockQuantity
     */
    public int getStockQuantity(){
        return stockQuantity;
    }

    /**
     * Gibt den Namen des Produktes zurück
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Gibt die ID des Produktes zurück
     * @return id
     */
    public int getId(){return id;}
}