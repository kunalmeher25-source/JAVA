package Arrays;
//Find the sum of all numbers greater than 10.
public class array_11 {
    public static void main(String[] args) {
        int sum=0;
        int[] numbers = {12, 5, 18, 7, 20, 3, 15};
        for(int element:numbers){
            if (element>=10) {
                sum+=element;
            }
        }
        System.out.println(sum);

    }
}
