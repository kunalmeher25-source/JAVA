package While;

public class while_4 {
    public static void main(String[] args) {
        int sum=0;
        int a=54321;
        while(a>0){
            int digit=a%10;
            sum=sum+digit;
            a=a/10;
        }
        System.out.println(sum);
    }
}
