package Practices;

import java.util.Scanner;

public class gretestone {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int a=sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int b=sc.nextInt();
        if (a>b)
            System.out.println("A is grater");
        else if(a<b)
            System.out.println("B is grater");
        else
            System.out.println("both are same");
    }
}
