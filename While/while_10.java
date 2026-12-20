package While;

public class while_10 {
    public static void main(String[] args) {
        int i=1;
        while (i<=4) {
            int j=1;
            while (j<=5-i) {
                System.out.print("* ");
                j++;
            }
            System.out.println();
            i++;
        }
    }
}
