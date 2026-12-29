abstract class BankAccount{
    private String accountholder;
    private int accountNumber;
    private double bankbalance;
    BankAccount(String accountholder,int accountNumber,double bankbalance){
        this.accountholder=accountholder;
        this.accountNumber=accountNumber;
        this.bankbalance=bankbalance;
    }
    abstract void calculateInterest();
    public void displayAccountdetails(){
        System.out.println("Account Holder Name: "+accountholder);
        System.out.println("Account Number: "+accountNumber);
        System.out.println("Account Balance: "+bankbalance);
    }
    public double getbalance(){
        return bankbalance;
    }
}
class SavingAccount extends BankAccount{
    SavingAccount(String accountholder,int accountNumber,int balance){
        super(accountholder,accountNumber,balance);
    }
    @Override
    void calculateInterest(){
        System.out.println("Total: "+getbalance()*4/100);
    } 
}
class CurrentAccount extends BankAccount{
    CurrentAccount(String accountholder,int accountNumber,int balance){
        super(accountholder,accountNumber,balance);
    }
    @Override
    void calculateInterest(){
        System.out.println("Total: "+getbalance()*2/100);
    }
}
class FixedDepositeAccount extends BankAccount{
    FixedDepositeAccount(String accountholder,int accountNumber,int balance){
        super(accountholder,accountNumber,balance);
    }
    @Override
    void calculateInterest(){
        System.out.println("Total: "+getbalance()*7/100);
    }

}
public class bank_system {
    public static void main(String[] args) {
        BankAccount B=new SavingAccount("Kunal Meher", 1277, 7100);
        B.displayAccountdetails();
        B.calculateInterest();
    }
}
