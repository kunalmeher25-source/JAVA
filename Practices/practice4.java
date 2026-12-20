package Practices;
// 90-100=A
// 75-89=B
// 60-74=C
// 40-59=D

import java.util.Scanner;

public class practice4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Your Mark:");
        int A=sc.nextInt();
        if (A>=90)
            System.out.println("Your Grade Is A");
        else if(A>=75)
            System.out.println("Your Grade Is B");
        else if(A>=60)
            System.out.println("Your Grade Is C");
        else if(A>=40)
            System.out.println("Your Grade Is D");
        else
            System.out.println("Your Are Fail");
    }
}
