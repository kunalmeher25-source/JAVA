package Arrays;

public class for_each_loop {
    public static void main(String[] args) {
        int sum=0;
        int [] marks={12, 7, 15, 20, 8, 11, 6};
        for(int element:marks)
            if (element%2==0) {
                sum+=element;
            }
            System.out.println(sum);
    }
}
