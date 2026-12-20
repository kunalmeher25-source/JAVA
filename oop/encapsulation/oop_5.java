package oop.encapsulation;
class Tommy{
    public void hit(){
        System.out.println("hiting the enemy...");
    }
    public void run(){
        System.out.println("Run from the enemy...");
    }
    public void fire(){
        System.out.println("firing the enemy...");
    }
}
public class oop_5 {
    public static void main(String[] args) {
        Tommy player1=new Tommy();
        player1.fire();
    }
    
}
