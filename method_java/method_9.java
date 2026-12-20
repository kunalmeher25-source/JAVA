package method_java;

public class method_9 {
    static int user(int a){
        int sum=0;
        for(int i=1; i<=a;i++){
            sum+=i;
        }
        return sum;
    }
    public static void main(String[] args) {
        int x=5;
        int s=user(x);
        System.out.println(s);
    }
}
