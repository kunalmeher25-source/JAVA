package Practices;

import java.util.Scanner;

public class switch_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a=sc.nextInt();
        System.out.print("Enter an operoter: ");
        char b=sc.next().charAt(0);
        System.out.print("Enter second number: ");
        int c=sc.nextInt();
        switch (b) {
            case '+':
                System.out.println("Result: "+(a+c));
                break;
            case '-':
                System.out.println("Result: "+(a-c));
                break;
            case '*':
                System.out.println("Result: "+a*c);
                break;
            case '/':
                System.out.println("Result: "+a/c);
                break;
        
            default:
                System.out.println("none");
                break;
        }
    }
}
