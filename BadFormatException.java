
//import statement
import java.util.InputMismatchException;

/**
 * Custom exception class to handle bad format errors in bank account data
 */
public class BadFormatException extends InputMismatchException{
    /**
     * Default constructor
     */
    public BadFormatException(){
        super();
    }
    /**
     * Constructor with error message
     * @param message description of the format error
     */
    public BadFormatException(String message){
        super(message);
    }
}