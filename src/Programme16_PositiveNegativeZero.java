import java.util.Scanner;

public class Programme16_PositiveNegativeZero {
    /**
     * Write the java program to check if enter number is “POSITIVE”, “NEGATIVE” or
     * “ZERO”
     */
    public static void main(String[] args) {
        Scanner pnz = new Scanner(System.in);     //scanner
        System.out.print("Enter any number: ");
        int num = pnz.nextInt();
        pnz.close();
        num1(num);         //calling
    }

    public static void num1(int number) {
        if (number > 0) {                                //if else
            System.out.println(number + " is POSITIVE.");
        } else if (number < 0) {
            System.out.println(number + " is NEGATIVE.");
        } else {
            System.out.println(number + " is ZERO.");
        }
    }
}

