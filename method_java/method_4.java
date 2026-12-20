package method_java;
public class method_4 {
    static int logic2(int x,int y){
        int z;
        if (x>y) {
            z=x;
        }
        else{
            z=y;
        }
        return z;
    }
    public static void main(String[] args) {
        int a=3;
        int b=5;
        int c;
        c=logic2(a, b);
        System.out.println(c);
    }
}
