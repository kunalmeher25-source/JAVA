package method_java;

public class method_18 {
    //int count=0;
    static int sumPositive(int[] numbers,int count){
        for(int i=0; i<numbers.length;i++){
            if (0<=numbers[i]) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[] numbers = {-5, 10, -2, 7, 3, -8};
        int result=sumPositive(numbers, 0);
        System.out.println(result);
    }
}
