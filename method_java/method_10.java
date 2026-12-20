package method_java;

public class method_10 {
    static int[] countEven(int []numbers){
        int count=0;
        for(int i=0; i<numbers.length;i++){
            if (numbers[i]%2==0) {
                count++;
            }
        }
        int [] even=new int[count];
        int index=0;
        for(int i=0; i<numbers.length;i++){
            if (numbers[i]%2==0){
                even[index]=numbers[i];
                index++;
            }
        }
        return even;
    }
    public static void main(String[] args) {
        int[]numbers={4, 7, 2, 9, 6, 3};
        int[] a=countEven(numbers);
        for(int element:a){
            System.out.print(element+",");
        }
    }
}
