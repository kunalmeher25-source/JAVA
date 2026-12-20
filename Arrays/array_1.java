package Arrays;

public class array_1 {
    public static void main(String[] args) {
        float sum=0;
        float [] numbers={1.1f,2.2f,3.3f,4.4f,5.5f,6.6f};
        for(float element:numbers)
        sum+=element;
        System.out.println(sum);
    }
}
