/**
 * @author Mattis Pallokat
 * @author Yacine Si-Mohammed
 * @version 1.0
 * Klasse definiert die Attribute als auch Methoden die für eine Bestellung benötigt werden.
 */

public class Order {

    private int orderId;
    private Product product;
    private int quantity;

    /** Mögliche Zustände einer Bestellung. */
    public enum Status {NEW, PROCESSING, COMPLETED, FAILED}
    private Status status = Status.NEW;

    /**
     * Erstellt ein Objekt der Klasse Order mit den folgenden Attributen:
     * @param orderId Id der Bestellung
     * @param product bestelltes Produkt
     * @param quantity Bestellmenge
     * @throws IllegalArgumentException wird geworfen, wenn Attribute negativ oder Null sind.
     */
    public Order(int orderId, Product product, int quantity)throws IllegalArgumentException {
        if(orderId <= 0 || product == null || quantity <= 0){
            throw new IllegalArgumentException("Values can't be negative or Null!");
        }
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
    }

    /**
     * Gibt den Gesamtpreis der Bestellung zurück
     * @return price
     */
    public double getTotalPrice(){
        double price =product.getPrice() * quantity;
        return price;
    }

    /**
     * Ändert den Status der Order
     * @param s gewünschter Status
     * @throws IllegalArgumentException wenn s null ist
     */
    public void changeStatus(Status s)throws IllegalArgumentException{
        if(s == null){
            throw new IllegalArgumentException("Status can't be Null!");
        }
        else{
            status = s;
        }
    }

    /**
     * Gibt das Objekt Product zurück
     * @return product
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Gibt die Höhe der Bestellung zurück
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Gibt den Status der Bestellung zurück
     * @return status
     */
    public Status getStatus() {
        return status;
    }

    /**
     * Gibt die Id der Bestellung zurück
     * @return orderId
     */
    public int getId(){return orderId;}
}

