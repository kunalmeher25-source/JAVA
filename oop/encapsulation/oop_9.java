package oop.encapsulation;
class Bankaccount{
    private double balance=1000;
    public double deposit(double amount){
        if (amount>0) {
            balance=balance+amount;
        }
        else{
            System.out.println("Invalid Balance");
        }
        return balance;
    }
    public double withdraw(double amount1){
        if (amount1==0) {
            System.out.println("Your Amount Is Zero...");
        }
        else if(amount1<0){
            System.out.println("Your Balance Is Negetive...");
        }
        else if(amount1 > balance){
    System.out.println("Insufficient Balance!");
    }
    else {
    balance = balance - amount1;
    }
    return balance;
        }
    public double getbalance(){
        return balance;
    }
}
public class oop_9 {
    public static void main(String[] args) {
        Bankaccount sc=new Bankaccount();
        sc.withdraw(-500);
        System.out.println(sc.getbalance());
        
    }
}
