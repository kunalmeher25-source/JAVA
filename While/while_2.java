package While;

import java.util.Scanner;

public class while_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a=sc.nextInt();
        int sum = 0;
        while(a>0){
            int digit=a%10;
            sum=sum+digit;
            a=a/10;
            System.out.println(sum);
        }
    }
}
