package method_java;

public class method_12 {
    static int findsmallest(int[]number){
        int smallest=number[0];
        for(int i=0; i<number.length;i++){
            if (number[i]<smallest) {
                smallest=number[i];
            }
        }
        return smallest;
    }
    public static void main(String[] args) {
        int[]marks={45, 12, 78, 6, 34, 19};
        int result=findsmallest(marks);
        System.out.println(result);
    }
}
