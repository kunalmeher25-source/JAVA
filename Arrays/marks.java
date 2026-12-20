package Arrays;

public class marks {
    public static void main(String[] args) {
        int [] marks={12,13,14,15,16,17};
            /*for(int i=marks.length-1; i>=0;i--){
                System.out.println(marks[i]);
                */
               //for-each loop
            for(int element:marks){
                System.out.println(element);
        }
    }
}
