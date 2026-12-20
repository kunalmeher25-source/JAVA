package method_java;
public class method_13 {
    static int sumOdd(int[] numbers){
    int count=0;
    for(int i=0; i<numbers.length;i++){
        if (numbers[i]%2!=0) {
            count+=numbers[i];
        }
    }
    return count;
}
    public static void main(String[] args) {
        int[] marks={4, 7, 2, 9, 5, 8};
        int result=sumOdd(marks);
        System.out.println(result);
    }
}
