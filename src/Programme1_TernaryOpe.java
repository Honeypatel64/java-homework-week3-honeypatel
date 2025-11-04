import java.util.Scanner;


/**
 * Write a java program that tells us that Input number is odd or even?
 */

public class Programme1_TernaryOpe {
    public static void num(int number) {
        String ans = ((number % 2 == 0) ? "even" : "odd");  // ternary operator
        System.out.println("The number " + number + " is " + ans + ".");

    }

    // main method
    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);   // create object
        System.out.println("Enter a number ");
        int number = t.nextInt();
        num(number);   // calling
        t.close();
    }


}


