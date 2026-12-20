package oop.encapsulation;
class Employee{
    int id;
    int salary;
    String name;
    public void printdetail(){
        System.out.println("my name is: " + name);
        System.out.println("my id is: " + id);
    }
    public int getsalary(){
        return salary;
    }
}
public class custom_class {
    public static void main(String[] args) {
        Employee kunal=new Employee();
        Employee itish=new Employee();
        itish.id=15;
        itish.salary=34;
        itish.name="itish";
        kunal.id=12;
        kunal.salary=24;
        kunal.name="kunal";
        System.out.println(itish.getsalary());
        kunal.printdetail();
    }
}
