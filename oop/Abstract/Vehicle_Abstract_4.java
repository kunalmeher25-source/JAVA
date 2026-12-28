
abstract class Vehicle{
    String brand;
    int speed;
    Vehicle(String brand,int speed){
        this.brand=brand;
        this.speed=speed;
    }
    abstract void calculateRentalcost();
    void displaydetails(){
        System.out.println("Brand: "+brand); 
        System.out.println("Speed: "+speed);
    }
}
class Car extends Vehicle{
    int rentalDays;
    Car(String brand,int speed,int rentalDays){
        super(brand,speed);
        this.rentalDays=rentalDays;
    }
    @Override
    void calculateRentalcost() {
        System.out.println("Car's Total Cost: "+rentalDays*2000);
    }
}
class Bike extends Vehicle{
    int rentalDays;
    Bike(String brand,int speed,int rentalDays){
        super(brand,speed);
        this.rentalDays=rentalDays;
    }
    @Override
    void calculateRentalcost() {
        System.out.println("Bike's Total Cost: "+rentalDays*500);
    }
}
public class Vehicle_Abstract_4 {
    public static void main(String[] args) {
        System.out.println("Total Cost: ");
        Vehicle C=new Car("BMW", 120, 5);
        C.displaydetails();
        C.calculateRentalcost();
        Vehicle B=new Bike("BAJAJ", 70, 4);
        B.displaydetails();
        B.calculateRentalcost();
    }
}
