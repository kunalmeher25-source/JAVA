class State_Bank{
    private String accountHolder;
    private int accountNumber;
    private double accountbalance;
    State_Bank(String accountHolder,int accountNumber,double accountbalance){
        this.accountHolder=accountHolder;
        this.accountNumber=accountNumber;
        this.accountbalance=accountbalance;
    }
    void displayAccountDetails(){
        System.out.println("---Your Current Status---");
        System.out.println("Account Holdername: "+accountHolder);
        System.out.println("Account Number: "+accountNumber);
        System.out.println("Current Balance: "+getaccountbalance());
    }
    public String getaccountHolder(){
        return accountHolder;
    }
    public int getaccountNumber(){
        return accountNumber;
    }
    public double getaccountbalance(){
        return accountbalance;
    }
    void deposite(double amount){
        if (amount>0) {
            accountbalance=amount+accountbalance;
        }
        else if (amount==0) {
            System.out.println("You Enter 0");
        }
        else if (0>amount) {
            System.out.println("You Enter Invalid Number");
        }
        System.out.println("Deposited Amount: "+accountbalance);
    }
    boolean withdraw(double amount){
         if (amount<=0) {
            System.out.println("Invalid Withdrawl Amount!");
            return false;
         }
         if (amount>accountbalance) {
            System.out.println("Insufficent Balance!");
            return false;
         }
        accountbalance=accountbalance-amount;
        System.out.println("Withdrawn Amount: " + amount);
        System.out.println("Withdrawal Successful!");
        return true;
    }
    boolean transfer(State_Bank receiver,double amount){
       if (amount<=0) {
          System.out.println("Invalid Transfer Amount!");
          return false;  
       }
       if(amount>accountbalance) {
            System.out.println("Insufficent Balance!");
            return false;
        }
        if (this==receiver) {
            System.out.println("Send a Valid User!");
            return false;
        }
        this.accountbalance=accountbalance-amount;
        receiver.accountbalance=amount+receiver.accountbalance;
        System.out.println(amount+" Money Transfer Sucessfully!");
        return true;
    }
}
public class SBI{
    public static void main(String[] args) {
        State_Bank bank1=new State_Bank("Kunal Meher", 1001, 8000);
        State_Bank bank2=new State_Bank("Itish Behera", 1002, 1000);
        bank1.transfer(bank2, 2000);
        bank1.displayAccountDetails();
        bank2.displayAccountDetails();
        
    }
}