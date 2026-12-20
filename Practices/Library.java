package Practices;

import java.util.Scanner;
class Library1{
    String []books;
    int no_of_books;
    Library1(){
        this.books=new String[100];
        this.no_of_books=0;
    }
    void addbooks(String book){
        books[no_of_books]=book;
        no_of_books++;
        System.out.println(book + " has been added!");
    }
    void availablebook(){
        System.out.println("Currently Available Books Are: ");
        for (String book:books){
            if (book==null) {
                continue;
            }
            System.out.println("*"+book+"*");
        }
    }
    void issuedbook(String book){
        for(int i=0;i<books.length;i++){
            if (books[i].equals(book)) {
                System.out.println(book+" Book Has Been Issued!");
                books[i]=null;
                return;
            }
            System.out.println("->"+book);
        }
        System.out.println();
    }
    void returnbook(String book){
         addbooks(book);
    }
}
public class Library{
    public static void main(String[] args) {
        Library1 Lib=new Library1();
        Lib.addbooks("Java");
        Lib.addbooks("Python");
        Lib.addbooks("C");
        Lib.availablebook();
        Lib.issuedbook("Java");
        Lib.availablebook();
        Lib.addbooks("Java");
        Lib.availablebook();

    }
}
