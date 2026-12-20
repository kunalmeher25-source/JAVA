package oop.encapsulation;
class displayinfo{
    public void name(String name){
        System.out.println("Name: "+name);
    }
    public void age(int age){
        System.out.println("age: "+age);
    }
}
public class oop_6 {
    public static void main(String[] args) {
        displayinfo students=new displayinfo();
        students.name("kunal meher");
        students.age(20);
        students.name("rahul meher");
        students.age(19);
    }
}
