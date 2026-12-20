package method_java.mehod_overloading;

public class m_o3 {
    static int add(int a,int b){
        return a+b;
    }
    static double add(double a,double b){
        return a+b;
    }
    public static void main(String[] args) {
        int a=10;
        int b=20;
        int c=add(a, b);
        double d=10.5;
        double e=20.5;
        double f=add(d, e);
        System.out.println(c);
        System.out.println(f);
    }
}
