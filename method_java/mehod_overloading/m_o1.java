package method_java.mehod_overloading;

public class m_o1 {
    static int class1(int a,int b){
        return a+b;
    }
    static int class1(int a,int b,int c){
        return a+b+c;
    }
    public static void main(String[] args) {
        int a=10;
        int b=20;
        int c=30;
        int z=class1(a, b);
        System.out.println(z);
        int x=class1(a, b, c);
        System.out.println(x);
    }
}
