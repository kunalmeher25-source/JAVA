
import java.util.Scanner;

public class odd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int A=sc.nextInt();
        int sum = 0;
        for (int i=1; i<=A; i++){
            sum = sum + i;
        }
        System.out.println(sum);
    }
}
