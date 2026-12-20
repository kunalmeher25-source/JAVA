package Arrays;

public class array_3 {
    public static void main(String[] args) {
        int sum=0;
        int avg=0;
        int[] marks={12,23,34,45,56};
        for(int element:marks){
            sum+=element;
            avg=(sum)/marks.length;
        }
        System.out.println(avg);
    }
}
