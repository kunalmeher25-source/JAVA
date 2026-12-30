package Practices;
abstract class FoodItem{
    private String FoodName;
    private int Quantity;
    private int BasePrice;
    private double TotalPrice=0;
    FoodItem(String FoodName,int Quantity,int BasePrice){
        this.FoodName=FoodName;
        this.Quantity=Quantity;
        this.BasePrice=BasePrice;
    }
    abstract void calculatePrice();
    public void showBillDetails(){
        System.out.println("Your Food Name: "+FoodName);
        System.out.println("Your Total Quantity: "+Quantity);
        System.out.println("Per Item's Price is: "+BasePrice);
        System.out.println("Total Bill is: "+TotalPrice);
    }
    protected void setPrice(double price){
        this.TotalPrice=price;
    }
    public int getQuantity() {
        return Quantity;
    }

    public int getBasePrice() {
        return BasePrice;
    }
    public void setQuantity(int Quantity){
        if (Quantity>0) {
            this.Quantity=Quantity;
            calculatePrice();
        }
        else{
            System.out.println("Enter A Valid Quantity!");
        }
    }
}
class Pizza extends FoodItem{
    Pizza(String FoodName,int Quantity,int BasePrice){
        super(FoodName,Quantity,BasePrice);
    }
    void calculatePrice(){
        double total=getBasePrice()*getQuantity()+50;
        setPrice(total);
        System.out.println();
    }
}
class Burger extends FoodItem{
    Burger(String FoodName,int Quantity,int BasePrice){
        super(FoodName,Quantity,BasePrice);
    }
    void calculatePrice(){
        double total=getBasePrice()*getQuantity()+20;
        setPrice(total);
    }
    
}
public class Food_Ordder_System {
    public static void main(String[] args) {
        FoodItem Food1=new Pizza("ChizzBlast Pizza", 2, 299);
        Burger Food2=new Burger("Veg Burger", 2, 70);
        Food1.calculatePrice();
        Food1.showBillDetails();

        System.out.println("-------------------------------");

        Food2.calculatePrice();
        Food2.showBillDetails();
    }
}
