package method_java.mehod_overloading;
public class m_06 {
    static int calculate(int a, int b){
        if (a>b) {
            return a;
        }
        else{
            return b;
        }
    }
    static int calculate(int a, int b,int c){
        if (a> b && a>c) {
            return a;
        }
        else if (b>a && b>c){
            return b;
        }
        else if (c>a && c>b){
        }
        return c;
    }
    static double calculate(double a, double b,char operation){
        if (operation=='+') {
            return a+b;
        }
        else if (operation=='-') {
            return a-b;
        }
        else if (operation=='*') {
            return a*b;
        }
        else if (operation=='/') {
            return a/b;
        }
        else{
            return 0;
        }
    }
    public static void main(String[] args) {
        int a=10;
        int b=25;
        int z=calculate(a, b);
        int c=10;
        int d=25;
        int e=17;
        int x=calculate(c, d,e);
        double f=20.0;
        double g=15.0;
        char operation='*';
        double y=calculate(f, g, operation);
        System.out.println(z);
        System.out.println(x);
        System.out.println(y);
    }
}
