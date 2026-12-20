package oop.Inheritance.Prectice_set;
class Cilynder{
    private int radius;
    private int height;
    Cilynder(int radius,int height){
        this.radius=radius;
        this.height=height;
    }
    public int getRadius(){
        return radius;
    }
    public void setRadius(int radius){
        this.radius=radius;
    }
    public int getHeight(){
        return height;
    }
    public void setHeight(int height){
        this.height=height;
    }
}
public class radius_of_circle {
    public static void main(String[] args) {
        Cilynder myCilynder=new Cilynder(12, 9);
        System.out.println(myCilynder.getHeight());
    }
}
