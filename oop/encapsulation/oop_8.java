package oop.encapsulation;
class Employee8{
    private String name = "Kunal";
    private int salary = 15000;
    public String getname(){
        return name;
    }
    public void setname(String n){
         name=n;
    }
    public int getSalary(){
        return salary;
    }
    public void setSalary(int s){
         salary=s;
    }
}
public class oop_8 {
    public static void main(String[] args) {
        Employee8 em=new Employee8();
        em.setname("Name: "+"Rahul");
        em.setSalary(3000);
        System.out.println(em.getname());
        System.out.println(em.getSalary());
    }
}
