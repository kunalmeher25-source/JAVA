package method_java;

public class method_11 {
    static void findsecondlarge(int[]number){
        int larger=number[0];
        int second_larger=number[1];
        for(int i=0; i<number.length;i++){
            if (number[i]>larger) {
                second_larger=larger;
                larger=number[i];
            }
            else if
            (number[i]>second_larger) {
                second_larger=number[i];
            }
        }
        System.out.println("larger: "+larger);
        System.out.println("second_larger: "+second_larger);
}
public static void main(String[] args) {
    int[]number={10, 25, 7, 42, 18, 35};
    findsecondlarge(number);
}
}