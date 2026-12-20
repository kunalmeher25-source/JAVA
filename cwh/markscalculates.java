package cwh;

import java.util.Scanner;

public class markscalculates {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.print("English:");
            int A=sc.nextInt();
            System.out.print("HIndi:");
            int B=sc.nextInt();
            System.out.print("Odia:");
            int C=sc.nextInt();
            int sum=(A+B+C);
            System.out.println("your total mark is:"+sum);
        }
    
}