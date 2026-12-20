package Practices;
import java.util.Random;
import java.util.Scanner;
class Game{
    public int number;
    public int inputnumber;
    public int numberofGusses=0;
    Game(){
        Random rand=new Random();
        this.number=rand.nextInt(100);
    }
    public int getnumberofGusses(){
        return numberofGusses;
    }
    public void setnumberofGusses(int n){
        this.numberofGusses=n;
    }
    void TakeUserInput(){
        System.out.println("Guess the number: ");
        Scanner sc=new Scanner(System.in);
        this.inputnumber=sc.nextInt();

    }
    boolean IsCorrectNumber(){
        numberofGusses++;
        if (inputnumber==number) {
            System.out.println("your guessed it right,it was "+number+" in "+numberofGusses+" attempts");
            return true;
        }
        else if(inputnumber>number){
            System.out.println("number is too high...");
        }
        else if(inputnumber<number){
            System.out.println("number is too low...");
        }
            return false;
    }
}

public class exerice {
    public static void main(String[] args) {
        Game g=new Game();
        boolean b = false;
        while (!b) {
            g.TakeUserInput();
            b=g.IsCorrectNumber();
         }
    }
}
