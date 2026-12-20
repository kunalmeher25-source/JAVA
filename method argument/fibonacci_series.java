public class fibonacci_series {
    static int series(int n){
        int a=0;
        int b=1;
        while (a<=10) {
            System.out.println(a+" ");
            int c=a+b;
             a=b;
             b=c;
        }
        return b;
    }
    public static void main(String[] args) {
        int n=series(10);
        System.out.print(n);
    }
}
