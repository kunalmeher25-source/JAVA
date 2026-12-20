package While;

import java.util.Scanner;

public class for_9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int factorial=1;
        System.out.println("Enter a number: ");
        int a=sc.nextInt();
        int i=a;
        while(i>=1){
            factorial=factorial*i;
            i--;
        }
        System.out.println(factorial);
    }
}
