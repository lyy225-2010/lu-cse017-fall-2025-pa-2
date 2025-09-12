
/**
 * Concrete class Savings to model a savings account at a Bank.
 */
public class Savings extends BankAccount{
    // Data members 
    private double YearlyInterestRate;
    /**
     * Constructor with three parameters
     * @param owner name of the owner
     * @param balance initial value for the balance
     * @param yInterestRate value of the yearly interest
     */
    public Savings(String owner, double balance, double yInterestRate){
        super(owner, balance);
        YearlyInterestRate = yInterestRate;
    }
    /**
     * Constructor with four parameters
     * @param number id number of the account
     * @param owner name of the owner
     * @param balance initial value for the balance
     * @param yInterestRate value of the yearly interest
     * @throws BadFormatException if account number format is invalid
     */
    public Savings(long number, String owner, double balance, double yInterestRate) throws BadFormatException{
        super(number, owner, balance);
        YearlyInterestRate = yInterestRate;
    }
    /**
     * Accessor for the yearly interest rate
     * @return value of the yearly interest rate
     */
    public double getYearlyInterest(){
        return YearlyInterestRate;
    }
    /**
     * Updater for the balance based on yearly interest
     * @return change in balance
     */
    public double applyMonthlyInterest(){
        double bal = (((YearlyInterestRate/12)/100)*balance);
        super.deposit(bal);
        return bal;
    }
    /**
     * Mutator for the yearly interest rate
     * @param y value of the new yearly interest rate
     */
    public void setYearlyInterest(double y){
        YearlyInterestRate = y;
    }
    /**
     * Accessor for the savings account attributes
     * @return formatted string with the object attributes
     */
    @Override
    public String toString(){
        return String.format("%-12s\t", "Savings") + super.toString() + String.format("\t%-4.2f", YearlyInterestRate);
    }
    /**
     * Accessor for the savings account attributes in a comma separated format
     * @return formatted string with the object attributes
     */
    public String fileString(){
        return "Savings,"+String.format("%s,%f", super.fileString(), YearlyInterestRate);
    }
}