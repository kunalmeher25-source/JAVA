package method_java.mehod_overloading;

public class m_o5 {
    static String display(String name){
        return name;
    }
    static String display(String name,int age){
        return "name: "+name+ " " + "age: "+age;
    }
    static String display(String name,int age,double marks){
        return "name: "+name+ " " + "age: "+age+" "+ "marks: "+marks;
    }
    public static void main(String[] args) {
        String name="kunalmeher";
        int age=20;
        double marks=75.5;
        String z=display(name);
        String x=display(name, age);
        String y=display(name, age, marks);
        System.out.println(z);
        System.out.println(x);
        System.out.println(y);
    }
}
