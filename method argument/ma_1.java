public class ma_1 {
    static int sum(int...numbers){
        int sum=0;
        for(int element:numbers){
            sum+=element;
        }
        return sum;
    }
    public static void main(String[] args) {
        int marks=sum(10, 20, 30, 40, 50);
        System.out.println(marks);
    }
}
