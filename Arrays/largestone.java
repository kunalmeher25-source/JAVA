package Arrays;

public class largestone {
    public static void main(String[] args) {
        int[] num = {25, 7, 42, 18, 56, 31, 12};
        int smallest=num[0];
        for(int element:num){
            if (element<smallest) {
                 smallest=element;
            }
        }
        System.out.println(smallest);
    }
}
