package Arrays;
public class array_7 {
    public static void main(String[] args) {
        int[]mark={1,4,6,8,7,6};
        int largest=mark[0];
        int second_largest=mark[1];
        for(int element:mark){
            if(element<largest){
                second_largest=largest;
                largest=element;
            }
            else if (element<second_largest) {
                second_largest=element;
            }
        }
        System.out.println(second_largest);
    }
}
