package Practices;
import java.util.Scanner;
public class passwordchecker {
    public static void main(String[] args) {
        System.out.println("You Have Only 3 Chance");
        Scanner sc=new Scanner(System.in);
        for (int b=1; b<=3; b++){
            System.out.print("Enter Your Passwoed: ");
            int A =sc.nextInt();
        if (A==1234){
            System.out.print("Password Is Correct");
            break;
        }else
            System.out.print("Try Again");
        }
    }
}
