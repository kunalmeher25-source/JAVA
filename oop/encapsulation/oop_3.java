package oop.encapsulation;
class square{
    int side;
    public void side(int s){
        side=s;
    }
    public int area(){
        return side*side;
    }
    public int area1(){
        return 4*side;
    }
}
public class oop_3 {
    public static void main(String[] args) {
        square s = new square();
        s.side(4);
        System.out.println(s.area());
        System.out.println(s.area1());

    }
}
