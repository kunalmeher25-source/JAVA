package Arrays;

public class array_10 {
    public static void main(String[] args) {
        int a=0;
        int sum=0;
        int[] numbers = {4, 7, 2, 9, 5, 7, 3};
        for(int element:numbers){
            if (element%2!=0) {
                sum+=element;
            }
        }
        System.out.println(sum);
}
}
