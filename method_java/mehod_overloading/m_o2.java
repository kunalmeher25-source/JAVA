package method_java.mehod_overloading;

public class m_o2 {
    static int multiply(int a,int b){
        return a*b;
    }
    static double multiply(double a,double b){
        return a*b;
    }
    public static void main(String[] args) {
        int a=3;
        int b=4;
        int z=multiply(a, b);
        double x=3;
        double y=3;
        double d=multiply(x, y);
        System.out.println(z);
        System.out.println(d);
    }
}
