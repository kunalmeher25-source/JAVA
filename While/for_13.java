package While;

import java.util.Scanner;

public class for_13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a=sc.nextInt();
        int sum=0;
        for(int i=0; i<=a; i=i+2){
            sum+=i;
        }
        System.out.println(sum);
    }
}
