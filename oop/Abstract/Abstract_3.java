package oop.Abstract;
interface Bicycle{
    void applyBreak(int decreament);
    void Speedup(int increament);
}
class Avoncycle implements Bicycle{
    void blowHorn(){
        System.out.println("Pee.. Pee.. Poo.. Poo..");
    }
    public void applyBreak(int decreament){
        System.out.println("Applying Break...");
    }
    public void Speedup(int increament){
        System.out.println("Applying SpeedUp...");
    }

}
public class Abstract_3 {
    public static void main(String[] args) {
        Avoncycle cycle=new Avoncycle();
        cycle.applyBreak(2);
    }
}
