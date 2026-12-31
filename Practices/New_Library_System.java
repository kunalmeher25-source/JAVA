package Practices;
abstract class LibraryItem{
    private String Itemname;
    private int ItemId;
    private boolean IsAvailable;
    LibraryItem(String Itemname,int ItemId,boolean IsAvailable){
        this.Itemname=Itemname;
        this.ItemId=ItemId;
        this.IsAvailable=IsAvailable;
    }
    public String getItemname(){
        return Itemname;
    }
    public int getItemId(){
        return ItemId;
    }
    public boolean getIsAvailable(){
        return IsAvailable;
    }
    abstract void displayItemdetails();
    public void borrowItem(){
        if (IsAvailable) {
            System.out.println("Item Borrowed Successfully!");
            IsAvailable=false;
        }
        else{
            System.out.println("No, This Item is not Available");
        }
    }
    public void returnItem(){
        if (!IsAvailable) {
            System.out.println("Item Returned Successfully!");
            IsAvailable=true;
        }
        else{
            System.out.println("Item is Available");
        }
    }
    public boolean CheckAvailableOrnot(){
        return IsAvailable;
    }
}
class Book extends LibraryItem{
    private String author;
    Book(String Itemname,int ItemId,boolean IsAvailable,String author){
        super(Itemname, ItemId, IsAvailable);
        this.author=author;
    }
    void displayItemdetails(){
        System.out.println("Book Name: "+getItemname());
        System.out.println("Book Id: "+getItemId());
        System.out.println("Author Name: "+author);
        System.out.println("Is Book Available: "+getIsAvailable());
    }
}
class Magazine extends LibraryItem{
    private String author;
    private int Issuenumber;
    Magazine(String Itemname,int ItemId,boolean IsAvailable,String author,int Issuenumber){
        super(Itemname, ItemId, IsAvailable);
        this.author=author;
        this.Issuenumber=Issuenumber;
    }
    void displayItemdetails(){
        System.out.println("Magazine Name: "+getItemname());
        System.out.println("Magazine Id: "+getItemId());
        System.out.println("Is Magazine Available: "+getIsAvailable());
        System.out.println("Author Name: "+author);
        System.out.println("Issue Number: "+Issuenumber);
    }
}
public class New_Library_System {
    public static void main(String[] args) {
        System.out.println("----------Book Sectoion----------");
        LibraryItem L=new Book("Java", 8, false, "Jems Gosling");
        L.displayItemdetails();
        L.borrowItem();
        L.returnItem();
        System.out.println("----------Magazine Sectoion----------");
        LibraryItem M=new Magazine("Endgame", 2017, false, "Rdj", 8);
        M.displayItemdetails();
        M.borrowItem();
        M.returnItem();
    }
}
