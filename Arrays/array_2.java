package Arrays;

public class array_2 {
    public static void main(String[] args) {
        int []marks={1,2,3,43,4,5};
        int num=43;
        boolean A=false;
        for(int element:marks){
            if(num==element){
                A=true;
                
            }
        }
        if (A==true) {
            System.out.println("Yes");
        }
        else{
            System.out.println("NOt");
        }
    }
}
