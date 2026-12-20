package oop.encapsulation;
class Employee3{
    private int salary=15000;
    public void setSalary(int s){
        salary=s;
    }
    public int getSalary(){
        return salary;
    }
}
public class oop_7 {
    public static void main(String[] args) {
        Employee3 e=new Employee3();
        e.setSalary(25000);
        System.out.println(e.getSalary());
    }
}
