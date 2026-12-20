package Practices;
import java.util.Scanner;
public class practice3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st Number:");
        int A=sc.nextInt();
        System.out.print("Enter 2st Number:");
        int B=sc.nextInt();
        if (A>B)
            System.out.println("A is Greater");
        else if (A==B)
            System.out.println("Number is Same");
        else
            System.out.println("B is Greater");
    }
}
