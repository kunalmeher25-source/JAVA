package While;
import java.util.Scanner;
public class palidrom {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter A palindrom: ");
        int a=sc.nextInt();
        int palindrom=0;
        int original=a;
        while(a>0){
            int digit=a%10;
            palindrom=palindrom*10+digit;
            a=a/10;
        }
        if (original==palindrom) {
            System.out.println(palindrom+"-:is palindrom");
        }
        else
            System.out.println(palindrom+"-:not a palindrom");
    }
}