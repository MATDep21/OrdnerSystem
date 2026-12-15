/**
 * @author Mattis Pallokat
 * @author Yacine Si-Mohammed
 * @version 1.0
 * Exception, die geworfen wird, wenn Bestellmenge größer ist als der Lagerbestand
 */
public class OutOfStockException extends RuntimeException {

    /**
     * Erstellt eine OutOfStockException
     * @param message Die auszugebende Fehlermeldung
     */
    public OutOfStockException(String message) {
        super(message);
    }
}