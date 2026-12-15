/**
 * @author
 * @author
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
     * Erstellt ein Objekt der Klasse mit den folgenden Attributen:
     * @param id ID des Produktes
     * @param name Name des Produktes
     * @param price Preis des Produktes
     * @param stockQuantity Lagerbestand des Produktes
     */
    public Product(int id, String name, double price, int stockQuantity){
    this.id = id;
    this.name = name;
    this.price = price;
    this.stockQuantity = stockQuantity;
    }

    /**
     *  Reduziert den Bestand des Produktes/Objekts
     * @param amount Zu reduzierender Bestand
     */
    public synchronized void reduceStock(int amount){
        if(stockQuantity < amount){
            throw new OutOfStockException("Not enough in stock!");
        }else{
            stockQuantity = stockQuantity - amount;
        }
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