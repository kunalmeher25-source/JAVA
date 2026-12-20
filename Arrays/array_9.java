package Arrays;
public class array_9 {
    public static void main(String[] args) {
    int[] numbers = {4, 7, 2, 9, 5, 7, 3};
    int a=0;
    for(int element:numbers){
        if (element%2==0) {
            a+=1;
        }
    }
    System.out.println(a);
}
}