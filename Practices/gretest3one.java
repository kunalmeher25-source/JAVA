package Practices;

import java.util.Scanner;

public class gretest3one {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int a=sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int b=sc.nextInt();
        System.out.print("Enter 3nd number: ");
        int c=sc.nextInt();
        if(a==b && b==c){

            System.out.println("all are equal");
        }
        else if(a>=b && b>=c){
            
            System.out.println("Largest number is: "+a);
        }
        else if(b>=c && c>=a){
            
            System.out.println("Largest number is: "+b);
        }
        else if(c>=b && b>=a){
            
            System.out.println("Largest number is: "+c);
        }
        
        
        
    }
}
