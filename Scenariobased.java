//A school wants to display “Welcome Students” whenever the program starts.
//Write a method displayMessage() and call it from main().
/*public class Scenariobased {
    static void display(){
        System.out.println("Welcome Students");
    }
    public static void main(String[] args){
        display();
    }
}   
*/
//Create a method addNumbers(int a, int b) that returns the sum.
//Use it to add two user-input numbers.
import java.util.Scanner;
public class Scenariobased {
    void Add(int a,int b){
        System.out.println("enter the two numbers ");
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the two numbers ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        Scenariobased obj=new Scenariobased();
        obj.Add(a,b);
    }
}