package Practices;

import java.util.Scanner;

public class agehard {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Your Age: ");
        int a=sc.nextInt();
        System.out.println("Are you have id proof: ");
        boolean b=sc.nextBoolean();
        if (a>=18)
            if(b)
                System.out.println("Entry Allowed");
            else
                System.out.println("id required");
        else
            System.out.println("Under Age");

    }
}
