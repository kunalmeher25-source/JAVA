package method_java;

public class method_14 {
    static int countGreater(int[] numbers, int limit){
        int count=0;
        for(int i=0; i<numbers.length;i++){
            if (numbers[i]>limit) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[]marks = {12, 5, 18, 7, 20, 3, 15};
        int result=countGreater(marks,10);
        System.out.println(result);
    }
}
