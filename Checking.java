
/**
 * Concrete class Checking to model a checking account at a Bank.
 */
public class Checking extends BankAccount{
    /**
     * Constructor with two parameters
     * @param owner name of the owner
     * @param balance initial value for the balance
     */
    public Checking(String owner, double balance){
        super(owner, balance);
    }
    /**
     * Constructor with three parameters
     * @param number id number of the account
     * @param owner name of the owner
     * @param balance initial value for the balance
     * @throws BadFormatException if account number format is invalid
     */
    public Checking(long number, String owner, double balance) throws BadFormatException{
        super(number, owner, balance);
    }
    /**
     * Accessor for the checking account attributes
     * @return formatted string with the object attributes
     */
    @Override
    public String toString(){
        return String.format("%-12s\t", "Checking") + super.toString();
    }
    /**
     * Accessor for the checking account attributes in a comma separated format
     * @return formatted string with the object attributes
     */
    public String fileString(){
        return "Checking,"+super.fileString();
    }
}