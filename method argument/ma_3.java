public class ma_3 {
    static int count(int...numbers){
        int total=0;
        for(int element:numbers){
            if (element%2==0) {
                total++;
            }
        }
        return total;
    }
    public static void main(String[] args) {
        int marks=count(10, 15, 22, 7, 8, 13, 40);
        System.out.println(marks);
    }
}
