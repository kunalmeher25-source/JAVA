package Practices;
import java.util.Scanner;

public class practice2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter A Number");
        int A=sc.nextInt();
        if (A==0)
            System.out.println("Entered Number is 0");
        else if (A<0)
            System.out.println("Entered Number is Negetive");
        else
            System.out.println("Entered Number is Positive");

    }
}
