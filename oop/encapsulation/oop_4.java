package oop.encapsulation;
class reactangle{
    int side;
    public void side(int s){
        side=s;
    }
    public int area(int length,
    int breath){
        return length*breath;
    }
    public int perimeter(int length,
    int breath){
        return 2*(length+breath);
    }
}
public class oop_4 {
    public static void main(String[] args) {
        reactangle kunal=new reactangle();
        int a=4;
        int length=30;
        int breath=35;
        kunal.side(4);
        System.out.println(kunal.area(length, breath));
        System.out.println(kunal.perimeter(length, breath));

    }
}
