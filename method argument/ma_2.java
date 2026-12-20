public class ma_2 {
    static int max(int...numbers){
        int larger=numbers[0];
        for(int element:numbers){
            if (element>larger) {
                larger=element;
            }
        }
        return larger;
    }
    public static void main(String[] args) {
        int marks=max(12, 45, 7, 89, 23, 56);
        System.out.println(marks);
    }
}
