package method_java;

public class method_7 {
    static String uppercase(String word){
        String z;
        z=word.toUpperCase();
        return z;
    }
    public static void main(String[] args) {
        String wo="kunal";
        String result=uppercase(wo);
        System.out.println(result);
    }
}