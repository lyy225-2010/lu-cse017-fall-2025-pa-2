
/**
 * Abstract class BankAccount to model the generic bank account
 */
public abstract class BankAccount{
    // Data members 
    private long number;
    private String owner;
    protected double balance;
    private static long nextNumber = 1111111111;
    /**
     * Constructor with two parameters
     * @param owner name of the owner
     * @param balance initial value for the balance
     */
    public BankAccount(String owner, double balance){
        this.number = nextNumber++;
        this.owner = owner;
        this.balance = balance;
    }
    /**
     * Constructor with three parameters
     * @param number id number of the account
     * @param owner name of the owner
     * @param balance initial value for the balance
     * @throws BadFormatException if account number format is invalid
     */
    public BankAccount(long number, String owner, double balance) throws BadFormatException{
        if (!(number+"").matches("\\d{10}"))
            throw new BadFormatException(String.format("Invalid account number ( %d ), must have 10 digits\n", number));
        this.number = number;
        this.owner = owner;
        this.balance = balance;
    }
    /**
     * Accessor for the account number
     * @return value of the account number
     */
    public long getNumber(){
        return number;
    }
    /**
     * Accessor for the account owner
     * @return value of the account owner
     */
    public String getOwner(){
        return owner;
    }
    /**
     * Accessor for the balance
     * @return value of the balance
     */
    public double getBalance(){
        return balance;
    }
    /**
     * Mutator for the account number
     * @param n value of the new account number
     */
    public void setNumber(long n){
        number = n;
    }
    /**
     * Mutator for the owner
     * @param o value of the new owner
     */
    public void setOwner(String o){
        owner = o;
    }
    /**
     * Mutator for the balance
     * @param amount value added to balance
     */
    public void deposit(double amount){
        balance += amount;
    }
    /**
     * Mutator for the balance
     * @param amount value removed to balance
     * @return success of the withdrawal
     * @throws IllegalTransactionException if insufficient funds for withdrawal
     */
    public boolean withdraw(double amount) throws IllegalTransactionException{
        if (balance < amount)
            throw new IllegalTransactionException("Withdrawal failed. Not enough credit in the account.");
        balance  = getBalance()-amount;
        return true;
    }
    /**
     * Accessor for the bank account attributes
     * @return formatted string with the object attributes
     */
    @Override
    public String toString(){
        return String.format("%-12d\t%-28s\t$%-14.2f", number, owner, balance);
    }
    /**
     * Accessor for the bank account attributes in a comma separated format
     * @return formatted string with the object attributes
     */
    public String fileString(){
        return String.format("%d,%s,%f",number, owner, balance);
    }
}