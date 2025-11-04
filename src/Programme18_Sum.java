public class Programme18_Sum {
    /**
     * Write a Java program to sum values of an array.
     */
    public static void main(String[] args) {
    sum();
    }

    public static void sum() {
        int[] numbers = {10,20,30,40,50};
        int sum = 0;
        for  (int num : numbers) {
            sum += num;
        }
        System.out.println("Sum value of an array: " +sum);
    }
}
