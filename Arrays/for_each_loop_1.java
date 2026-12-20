package Arrays;

public class for_each_loop_1 {
    public static void main(String[] args) {
        int largest=0;
        int[] numbers = {25, 7, 42, 18, 56, 31, 12};
        for(int element:numbers){
            if (element>largest) {
                largest=element;
            }
        }
        System.out.println(largest);
    }
}
