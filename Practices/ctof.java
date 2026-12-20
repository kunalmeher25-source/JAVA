package Practices;

import java.util.Scanner;

public class ctof {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a centrigate: ");
        double a=sc.nextInt();
        System.out.print("Farenhight is: "+ ((a * 9/5)+32));
    }
}
