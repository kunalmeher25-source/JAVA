package oop.encapsulation;
class Employee1{
    int salary;
    String name;
    public int getsalary(){
        return salary; 
    }
    public String getname(){
        return name;
    }
    public void setname(String n){
        name=n;
    }
}
public class oop_1 {

    public static void main(String[] args) {
        Employee1 kunal=new Employee1();
        kunal.salary=34;
        kunal.setname("cwh kunal");
        System.out.println(kunal.getname());
        System.out.println(kunal.getsalary());
    }
}