package cwh;

import java.util.Scanner;

public class kmtomiles {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a kilometer: ");
        float miles=s.nextFloat();
        System.out.println("This is Your mile: "+miles * 0.621371);

    }
}
