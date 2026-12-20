package Arrays;
public class array_5 {
    public static void main(String[] args) {
        int [] marks={1,2,3,4,5,6};
        int l=marks.length;
        int n=Math.floorDiv(l, 2);
        int temp;
        for(int i=0; i<n; i++){
            temp=marks[i];
            marks[i]=marks[l-i-1];
            marks[l-i-1]=temp;
        }
        for(int element:marks)
        System.out.print(element+" ");
    }
}