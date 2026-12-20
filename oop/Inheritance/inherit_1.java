package oop.Inheritance;
class Animal{
    String name;
    public void eat(){
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal{
    public void bark(){
        System.out.println("Dog is barking");
    }
}
public class inherit_1 {
    public static void main(String[] args) {
        Dog d=new Dog();
        d.name="Tommy";
        d.eat();
        d.bark();
        String a =d.name;
        System.out.println(a);
    }
}
