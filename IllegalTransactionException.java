
/**
 * Custom exception class to handle illegal transaction errors
 */
public class IllegalTransactionException extends Exception{
    /**
     * Default constructor
     */
    public IllegalTransactionException(){
        super();
    }
    /**
     * Constructor with error message
     * @param message description of the transaction error
     */
    public IllegalTransactionException(String message){
        super(message);
    }
}