package method_java;

public class method_15 {
    static int findFirstEven(int[] numbers){
        for(int i=0;i<numbers.length;i++){
            if (numbers[i]%2==0) {
                return numbers[i];
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] marks= {7, 9, 5, 12, 8, 3};
        int result=findFirstEven(marks);
        System.out.println(result);
    }
}
