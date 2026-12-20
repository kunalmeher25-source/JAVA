package Practices;

import java.util.Scanner;

public class positive{
     public static void main(String[] args) {
        Scanner kunal=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a=kunal.nextInt();
        if (a==0)
            System.out.println("this is zero");
        else if (a>0)
            System.out.println("this is a positive number");
        else
            System.out.println("this is a negetive number");
     }
}
