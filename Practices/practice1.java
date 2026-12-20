package Practices;
import java.util.Scanner;

public class practice1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter A Number:");
        int A=sc.nextInt();
        if (A%2==0)
            System.out.println("even number");
        else
            System.out.println("odd number");


    }
}
