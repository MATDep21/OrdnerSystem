/**
 * @author Mattis Pallokat
 * @author Yacine Si-Mohammed
 * @version 1.0
 * Exception, die geworfen werden soll, wenn ein Fehler in der Verarbeitung auftritt.
 */
public class OrderProcessingException extends RuntimeException {

    /**
     * Erstellt eine OrderProcessingException.
     * @param message auszugebende Nachricht
     */
    public OrderProcessingException(String message) {
        super(message);
    }

    /**
     * Erstellt eine OrderProcessingException, die die Fehlerursache beinhaltet und weitergibt.
     * @param message auszugebende Nachricht
     * @param cause Grund für die Exception
     */
    public OrderProcessingException(String message, Throwable cause){
        super(message, cause);
    }
}