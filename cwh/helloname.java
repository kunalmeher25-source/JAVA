package cwh;

import java.util.Scanner;

public class helloname {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("what is your name:");
        String name=s.next();
        System.out.println("HELLO "+ name.toLowerCase() +" HAVE A GOOD DAY ");
    }
}
