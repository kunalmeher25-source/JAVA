package oop.Abstract;
abstract class Animal{
    public abstract void sound();
}
class Kukur extends Animal{
    public void sound(){
        System.out.println("Dog Barks");
    }
}
class Lion extends Animal{
    public void sound(){
        System.out.println("Lion Roars");
    }
}
public class Abstract_2 {
    public static void main(String[] args) {
        Kukur ku=new Kukur();
        Lion li=new Lion();
        ku.sound();
        li.sound();
    }
}
