package method_java;

public class method_5 {
    static int Countvowel(String text){
        int count=0;
        for(int i=0;i<text.length();i++){
            char ab=text.charAt(i);
            if (ab=='a' ||ab=='e'||ab=='i'||ab=='o'||ab=='u') {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String text="kunalmeher";
        int result =Countvowel(text);
        System.out.println(result);
        
    }
}
