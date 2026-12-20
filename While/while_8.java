package While;

import java.util.Scanner;

public class while_8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a=sc.nextInt();
        int i=10;
        while (i>=1) {
            System.out.println(a+"x"+i+"="+(a*i));
            i--;
        }

    }
}
