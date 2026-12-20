package Arrays;

public class array_12 {
    public static void main(String[] args) {
        double avg=0;
        double sum=0;
        double[] numbers = {12, 5, 18, 7, 20, 3, 15};
        for(double element:numbers){
            sum+=element;
        }
        avg=sum/numbers.length;
        System.out.println(avg);
    }
}
