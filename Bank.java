
// import statements
import java.util.*;
import java.io.*;

/**
 * Concrete class Bank to model the interactions with BankAccounts at a Bank.
 */
public class Bank{
    // Data members 
    private BankAccount[] accounts;
    private int count;
    /**
     * Default constructor
     */
    public Bank(){
        accounts = new BankAccount[50];
        count = 0;
    }
    /**
     * Constructor with filename parameter
     * @param filename name of the file to read accounts from
     */
    public Bank(String filename){
        accounts = new BankAccount[50];
        count = 0;
        read(filename);
    }
    /**
     * Private method to read accounts from a file
     * @param filename name of the file to read from
     */
    private void read(String filename){
        try(Scanner sc = new Scanner(new FileInputStream(filename))){
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] info = line.split(",");
                
                try{
                    try{
                        info[1] = ""+(Long.parseLong(info[1]));
                    }catch(NumberFormatException E){
                        throw new BadFormatException(String.format("Invalid format for the account number \"%s\", must be a long integer\n", info[1]));
                    }
                    try{
                        info[3] = ""+(Double.parseDouble(info[3]));
                    }catch(NumberFormatException E){
                        throw new BadFormatException(String.format("Invalid format for the balance \"%s\", must be a double\n", info[3]));
                    }
                    switch(info[0]){
                        case "Checking":
                            add(new Checking(Long.parseLong(info[1]), info[2], Double.parseDouble(info[3])));
                            break;
                        case "Savings":
                            add(new Savings(Long.parseLong(info[1]), info[2], Double.parseDouble(info[3]), Double.parseDouble(info[4])));
                            break;
                        case "Investment":
                            add(new Investment(Long.parseLong(info[1]), info[2], Double.parseDouble(info[3]), info[4]));
                            break;
                        default:
                            throw new BadFormatException(String.format("Invalid type of account: %s, should be [Checking|Savings|Investment]\n", info[0]));
                    }
                }
                catch(BadFormatException E){
                    System.out.println("Error at line: " + line);
                    System.out.println(E.getMessage());
                }
            }
        }
        catch (FileNotFoundException E){
            System.out.println(E.getMessage());
        }
    }

    /**
     * Accessor for the number of accounts
     * @return number of accounts
     */
    public int size(){
        return count;
    }
    /**
     * Adder for new bank accounts
     * @param ba the new bank account
     */
    public void add(BankAccount ba){
        accounts[count++] = ba;
    }
    /**
     * Searcher for a specific bank account based on the id number
     * @param number target id number
     * @return target bank account
     */
    public BankAccount find(long number){
        for (int i = 0; i < count; i++){
            if (accounts[i].getNumber() == number){
                return accounts[i];
            }
        }
        return null;
    }
    /**
     * Remover for a specific bank account based on the id number
     * @param number target id number
     * @return target bank account
     */
    public BankAccount remove(long number){
        for (int i = 0; i < count; i++){
            if (accounts[i].getNumber() == number){
                BankAccount acc = accounts[i];
                for(int j = i; j < count; j++){
                    accounts[j] = accounts[j+1];
                }
                count--;
                return acc;
            }
        }
        return null;
    }
    /**
     * Sorting method for the accounts by balance using insertion sort
     */
    public void sort(){
        for (int i=1; i < count; i++) {
            BankAccount currentAcc = accounts[i];
            int j = i;
            while (j>0 && currentAcc.getBalance()<(accounts[j - 1].getBalance())){
                accounts[j] = accounts[j - 1];
                j--;
            }
            accounts[j] = currentAcc;
        }
    }
    /**
     * Accessor for the Bank attributes
     * @return formatted string with the object attributes
     */
    @Override
    public String toString(){
        String str = String.format("%-12s\t%-12s\t%-30s\t%-15s\t%s\n", "Type", "Number", "Owner", "Balance", "Interest/Type");

        for (int i = 0; i < count; i++){
            str += accounts[i].toString() + "\n";
        }

        return str;
    }
    /**
     * Saver for bank accounts to a file
     * @param filename name of the file to save accounts to
     */
    public void save(String filename){
        try(PrintWriter pw = new PrintWriter(new FileOutputStream(filename))){
            pw.print(accounts[0].fileString());
            for (int i = 1; i < count; i++){
                pw.print("\n"+accounts[i].fileString());
            }
        }
        catch(FileNotFoundException E){
            System.out.println(E.getMessage());
        }
    }
}