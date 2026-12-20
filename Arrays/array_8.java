package Arrays;

public class array_8 {
    public static void main(String[] args) {
        int [] nums = {25, 7, 42, 18, 56, 12};
        int smallest=nums[0];
        int second_smallest=nums[1];
        for(int element:nums){
            if (element<smallest) {
                second_smallest=smallest;
                smallest=element;
            }
            else if(element<second_smallest){
                second_smallest=element;
            }
        }
        System.out.println(second_smallest);
    }
}