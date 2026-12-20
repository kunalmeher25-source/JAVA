package oop.encapsulation;
import java.util.Scanner;
class bankaccount{
    int Balance;
    String name;
    int Rest_Balance;
    public void holder1(){
        Scanner ab=new Scanner(System.in);
        System.out.println("enter your Name: ");
        String z=ab.next();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your 4-digit Password: ");
        int a=sc.nextInt();
        if (a==1001) {
            System.out.println("Account Found!");
            name="Kunal Meher";
            Balance=5000;
            System.out.println("Account Number: 1001");
            System.out.println("Name: "+name);
            System.out.println("Current Balance: "+Balance);
            System.out.println("if you want to withdrawl : press 1");
            System.out.println("if you want to deposit : press 2");            
            int b=sc.nextInt();
            if (b==1) {
                System.out.print("Enter your Amount For Withdrawl: ");
                int c=sc.nextInt();
                Balance=Balance-c;
                System.out.println("Your Current Balance is: "+Balance);
                if (c>5000) {
                    System.out.println("Insufficent Balance Amount");
                }
            }
            else if(b==2){
                System.out.print("Enter your Amount For deposit: ");
                int d=sc.nextInt();
                 Balance=Balance+d;
                System.out.println("Your Current Balance is: "+Balance);

            }
        }
        else{
            System.out.println("Account Not Found");
        }
    }
}
public class banksystem {
    public static void main(String[] args) {
        bankaccount holder1=new bankaccount();
        holder1.holder1();
    }
}
