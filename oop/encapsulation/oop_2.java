package oop.encapsulation;
class Cellphone{
    public void ringing(){
        System.out.println("ringing...");
    }
    public void vibrating(){
        System.out.println("vibrating...");
    }
    public void callfriend(){
        System.out.println("calling mamina...");
    }
}
public class oop_2 {
    public static void main(String[] args) {
        Cellphone samsung=new Cellphone();
        samsung.callfriend();
    }
}
