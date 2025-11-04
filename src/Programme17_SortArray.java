import java.util.Arrays;

/**
 * Write a Java program to sort a numeric array and a string array.
 */

public class Programme17_SortArray {
    public static void main(String[] args) {
        sortArrays();
    }
    public static void sortArrays() {
        // Numeric array
        int[] numbers = {5, 2, 8, 1, 9, 3};

        // String array
        String[] names = {"Abc", "Bca", "Qrs", "Pqr", "Cab"};

        // Sorting both arrays
        Arrays.sort(numbers);
        Arrays.sort(names);

        // Displaying results
        System.out.println("Sorted numeric array: " + Arrays.toString(numbers));
        System.out.println("Sorted string array: " + Arrays.toString(names));
    }

}
