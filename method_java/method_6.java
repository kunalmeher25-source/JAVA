package method_java;

public class method_6 {
    static boolean checkpassword(String password){
        if (password.length()>=8) {
            return true;
        }
        else{
            return false;

        }
    }
    public static void main(String[] args) {
        String password="kunalmeher";
        boolean result=checkpassword(password);
        System.out.println(result);

    }
}
