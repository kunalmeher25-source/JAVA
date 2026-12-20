package While;

import java.util.Scanner;

public class while_7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a=sc.nextInt();
        int i=0;
        int count=0;
        int sum=0;
        while (count<a) {
            if (i%2==0) {
                sum=sum+i;
                count=count+1;
            }
            i++;
        }
        System.out.println(sum);
    }
}
