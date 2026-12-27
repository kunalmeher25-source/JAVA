package oop.Abstract;
abstract class Parent1{
    void Parent1(){
        System.out.println("I am abstract's constructor");
    }
    public void base1(){
        System.out.println("Hello");
    }
    abstract public void greet();
}
class child1 extends Parent1{
    void Parent1(){
        System.out.println("Kunal");
    }

    @Override
    public void greet() {
        System.out.println("i m greet");
    }
}
public class Abstract_1 {
    public static void main(String[] args) {
        child1 ch=new child1();
    }
}
