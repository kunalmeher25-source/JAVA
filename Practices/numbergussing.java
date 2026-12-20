package Practices;
import java.util.Scanner;
public class numbergussing {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        for (int i=1; i<=5; i++){
            System.out.println("Gusse A Number: ");
            int a=sc.nextInt();
            if (a==10){
                System.out.println("Congrulation! Your Guessing is Right");
                break;
            }
            else if (i==5){
                System.out.println("try again");
            }
            else if (a>10){
                System.out.println("too high");
            }
            else if (a<10)
                System.out.println("too low");
        }
    }
}
