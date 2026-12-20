package While;

public class while_5 {
    public static void main(String[] args) {
        int reverse=0;
        int a=12345;
        while(a>0){
            int digit=a%10;
            reverse=reverse*10+digit;
            a=a/10;
        }
        System.out.println(reverse);
    }
}
