public class Programme19_Average {
    /**
     * Write a Java program to calculate the average value of array elements.
     *
     */
    public static void main(String[] args) {
        average();

    }
    public static void average() {
        int[] numbers = {10, 20, 30, 40, 50}; // sample array
        int sum = 0;

        // Loop to calculate sum
        for (int num : numbers) {
            sum += num;
        }

        // Calculate average
        double average = (double) sum / numbers.length;

        // Print result
        System.out.println("Average value of array elements: " + average);
    }
}
