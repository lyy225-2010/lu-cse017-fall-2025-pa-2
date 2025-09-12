
/**
 * Concrete class Investment to model an investment account at a Bank.
 */
public class Investment extends BankAccount{
    // Data members 
    private String type;
    /**
     * Constructor with three parameters
     * @param owner name of the owner
     * @param balance initial value for the balance
     * @param type specific version of the investment account
     * @throws BadFormatException if investment type is invalid
     */
    public Investment(String owner, double balance, String type) throws BadFormatException{
        super(owner, balance);
        if (!(type.equals("Growth") || type.equals("Property") || type.equals("Shares")))
            throw new BadFormatException(String.format("Bad Investment type: \"%s\", should be [Property|Growth|Shares]\n",type));
        this.type = type;
    }
    /**
     * Constructor with four parameters
     * @param number id number of the account
     * @param owner name of the owner
     * @param balance initial value for the balance
     * @param type specific version of the investment account
     * @throws BadFormatException if account number or investment type is invalid
     */
    public Investment(long number, String owner, double balance, String type) throws BadFormatException{
        super(number, owner, balance);
        if (!type.equals("Growth") && !type.equals("Property") && !type.equals("Shares"))
            throw new BadFormatException(String.format("Bad Investment type: \"%s\", should be [Property|Growth|Shares]\n",type));
        this.type = type;
    }
    /**
     * Accessor for the type
     * @return value of the type
     */
    public String getType(){
        return type;
    }
    /**
     * Mutator for the type
     * @param type value of the new type
     * @throws BadFormatException if investment type is invalid
     */
    public void setType(String type) throws BadFormatException{
        if (!type.equals("Growth") && !type.equals("Property") && !type.equals("Shares"))
            throw new BadFormatException(String.format("Bad Investment type: \"%s\", should be [Property|Growth|Shares]\n",type));
        this.type = type;
    }
    /**
     * Updater for the balance based on risk
     * @param risk amount of risk in investment
     * @return change in balance
     */
    public double getProfitOrLoss(double risk){
        double bal = balance * ((risk >= 0.5) ? 0.05: -0.02);
        if (bal > 0)
            deposit(bal);
        else{
            try{
                withdraw(-1*bal);
            }
            catch(IllegalTransactionException E){
                System.out.println(E.getMessage());
            }
        }
        return bal;
    }
    /**
     * Accessor for the investment account attributes
     * @return formatted string with the object attributes
     */
    @Override
    public String toString(){
        return String.format("%-12s\t", "Investment") + super.toString() + String.format("\t%-10s", type);
    }
    /**
     * Accessor for the investment account attributes in a comma separated format
     * @return formatted string with the object attributes
     */
    public String fileString(){
        return "Investment,"+String.format("%s,%s",super.fileString(), type);
    }
}