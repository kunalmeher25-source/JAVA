package Practices;

public class practice9 {
    public static void main(String[] args) {
        int count=0;
        int[] numbers = {5, 2, 5, 8, 5, 3, 2};
        int target=5;
        for(int i=0;i<numbers.length;i++){
            if (target==numbers[i]) {
                count++;
            }
        }
        System.out.println(count);
    }
}
