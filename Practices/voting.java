package Practices;

import java.util.Scanner;

public class voting {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Your Age: ");
        int age=sc.nextInt();
        if (age>=18)
            System.out.println("Your are eligable for vote");
        else
            System.out.println("Your aren't eligable for vote");

    }
}
