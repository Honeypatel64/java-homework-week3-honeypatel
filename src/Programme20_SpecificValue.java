import java.util.Scanner;

/**
 * Write a Java program to test if an array contains a specific value.
 */

public class Programme20_SpecificValue {
    public static void main(String[] args) {
        int[] numbers = {5, 10, 15, 20, 25};

        Scanner sv = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int value = sv.nextInt();

        sValue(numbers, value); // Calling
    }

    public static void sValue(int[] array, int value) {
        boolean found = false;

        for (int num : array) {
            if (num == value) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(value + " is present in the array");
        } else {
            System.out.println(value + " is NOT present in the array");
        }
    }

}


