package oop.constuctor;
class Employee1{
    String name;
    int salary;
    Employee1(String name,int salary){
        this.name="Kunal";
        this.salary=12000;
    }
    public void display(){
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
    }
}
 public class con_1 {
    public static void main(String[] args) {

        Employee1 em = new Employee1("Rahul", 25000);
        Employee1 ev = new Employee1("Priya", 30000);
        em.display();
        ev.display();   
    }
}