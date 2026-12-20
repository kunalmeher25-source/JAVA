package While;

import java.util.Scanner;

/**
 * while_3
 */
public class while_3 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a=sc.nextInt();
        int reverse=0;
        while (a>0) {
            int digit=a%10;
            reverse=reverse*10+digit;
            a=a/10;
        }
        System.out.println(reverse);
    }
}