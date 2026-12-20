package method_java.mehod_overloading;

public class m_o4 {
    static int multiply(int a,int b){
        return a*b;
    }
    static int multiply(int a,int b,int c){
        return a*b*c;
    }
    static double multiply(double a,double b){
        return a*b;
    }
    public static void main(String[] args) {
        int a=6;
        int b=2;
        int c=multiply(a, b);
        int d=6;
        int e=2;
        int f=2;
        int g=multiply(d, e, f);
        double h=6.25;
        double i=2;
        double j=multiply(h, i);
        System.out.println(c);
        System.out.println(g);
        System.out.println(j);

    }
}
