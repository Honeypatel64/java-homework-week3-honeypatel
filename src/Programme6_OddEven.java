import java.util.Scanner;

public class Programme6_OddEven {
    /**
     *
     * Write a java program to input any number and find out if it’s odd or even
     */

    public static void num(int number) {
        if (number % 2 == 0) {
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }
    }

    public static void main(String[] args) {
        Scanner eo = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = eo.nextInt();

        //Programme6_OddEven obj = new Programme6_OddEven();   // object
        // obj.num(num);
        num(num);
        eo.close();
    }
}
