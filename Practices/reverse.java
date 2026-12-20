package Practices;

public class reverse {
    public static void main(String[] args) {
        int a=123456;
        int digit=0;
        int reverse=0;
        for(int i=0; i<=a; i++){
            digit=a%10;
            a=a/10;
            reverse=reverse*10+digit;

        }
        System.out.println(reverse);
        
    }

}
