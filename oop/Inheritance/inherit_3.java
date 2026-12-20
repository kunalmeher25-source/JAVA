package oop.Inheritance;

class Circle{
    public int radius;
    Circle(int r){
        this.radius=r;
    }
    public double area(){
        return Math.PI*radius*radius;
    }
  }
class Cylinder extends Circle{
    public int height;
     Cylinder(int r,int h) {
        super(r);
        this.height=h;
    }
     public double volume(){
        return Math.PI*this.radius*this.radius*height;
     }
     public double totalsurfacearea(){
        return 2*Math.PI*radius*(radius+height);
     }

}
public class inherit_3 {
    public static void main(String[] args) {
        Circle c=new Circle(5);
        System.out.println(c.area());
        Cylinder cy=new Cylinder(4, 9);
        System.out.println(cy.totalsurfacearea());

    }
}
