package method_java;

public class method_8 {
    static int square(int a){
        return a*a;
    }
    static int add(int x,int y){
        return square(y)+square(x);
    }
    public static void main(String[] args) {
        int a=12;
        int b=2;
        int s=add(a, b);
        System.out.println(s);
    }
}

