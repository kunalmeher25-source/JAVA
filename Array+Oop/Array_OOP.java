class Student{
    String Name;
    int RollNo;
    double marks;
    Student(String Name,int RollNo,double marks){
        this.Name=Name;
        this.RollNo=RollNo;
        this.marks=marks;
    }
    void displayStudents(){
        System.out.println("---Student Details---");
        System.out.println("Name: "+Name);
        System.out.println("Roll No: "+RollNo);
        System.out.println("Marks: "+marks);
        System.out.println();
    }
}
public class Array_OOP {
    public static void main(String[] args) {
        Student[]students=new Student[5];
        students[0]=new Student("Kunal", 33, 84.5);
        students[1]=new Student("Aman", 34, 83.5);
        students[2]=new Student("Bisesh", 35, 81.5);
        students[3]=new Student("Itish", 36, 85.5);
        students[4]=new Student("Aju", 37, 89.5);
        for(int i=0;i<students.length;i++){
            students[i].displayStudents();
        }
    }
}
