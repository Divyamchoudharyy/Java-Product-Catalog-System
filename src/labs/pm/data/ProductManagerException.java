package labs.pm.data;

/** Checked exception raised when a requested product cannot be found.
 * @author Divyam Choudhary
 */
public class ProductManagerException extends Exception {
    private static final long serialVersionUID = 1L;
    public ProductManagerException() { super(); }
    public ProductManagerException(String message) { super(message); }
    public ProductManagerException(String message, Throwable cause) { super(message, cause); }
}