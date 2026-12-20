package oop.constuctor;
class pin{
    int pin;
    pin(){
        this.pin=1001;
    }
    public void checkpin(int pin){
        if (this.pin==pin){
            System.out.println("Correct Password");
        }
        else{
            System.out.println("Password Invalid");
        }
    }
}
public class con_2 {
    public static void main(String[] args) {
        pin em=new pin();
        em.checkpin(1001);
    }
}
