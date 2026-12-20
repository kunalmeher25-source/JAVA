package Practices;

import java.util.Scanner;

public class evenodd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a even number: ");
        int a=sc.nextInt();
        if (a%2==0)
            System.err.println("this is a even number");
        else 
            System.out.println("this is an odd number");
    }
}
