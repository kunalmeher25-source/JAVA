package method_java;

public class method_16 {
    static int findPosition(int[] numbers, int target){
        for(int i=0;i<numbers.length;i++){
            if (target==numbers[i]) {
                return i;
            }   
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] numbers = {10, 25, 7, 42, 18};
        int targrt=42;
        int z=findPosition(numbers, targrt);
        System.out.println(z);
    }
}
