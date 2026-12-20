package oop.Inheritance;
class Employee5{
    String name;
    int salary;
    public void displayDetails(){
        System.out.println("Employee Name:"+name);
        System.out.println("Salary:"+salary);
    }
}
class Manager extends Employee5{
    String department;
    public void displayDepartment(){
        System.out.println("Department:"+department);
    }
}
public class inherit_2 {
    public static void main(String[] args) {
        Manager man=new Manager();
        man.name="Kunal";
        man.salary=25000;
        man.department="IT";
        man.displayDepartment();
        man.displayDetails();
    }
}
