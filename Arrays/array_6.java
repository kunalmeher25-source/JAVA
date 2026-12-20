package Arrays;

public class array_6 {
    public static void main(String[] args) {
        boolean sort=true;
        int [] arr={2,4,5,783,4,8,9};
        for(int i=0; i<=arr.length; i++){
            if(arr[i]>arr[i+1]){
                sort=false;
                break;
            }
        }
            if (sort) {
                System.out.println("sorted");
            }
                else
                    System.out.println("not sorted");
    }
}
