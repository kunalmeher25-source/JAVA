package method_java;

public class method_17 {
    static int countOccurrences(int[] numbers, int target ){
        int count=0;
        for(int i=0; i<numbers.length;i++){
            if (target==numbers[i]) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[]marks={5, 2, 5, 8, 5, 3, 2};
        int z=countOccurrences(marks, 5);
        System.out.println(z);
    }
}
