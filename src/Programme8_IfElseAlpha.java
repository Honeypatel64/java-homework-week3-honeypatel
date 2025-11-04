import java.util.Scanner;

public class Programme8_IfElseAlpha {
    /**
     *
     * Input any alphabet from “A" to “F” and print their city name accordingly (use if else) if
     * any other alphabet should be invalid entry
     */
    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);   //scanner
        System.out.println("Enter Alphabet from A to F: ");
        char alphabet = a.next().charAt(0);
        a.close();
        city(alphabet);   // calling
    }
    public static void city(char alphabet){
        if (alphabet == 'A') {
            System.out.println("Ahmedabad");
        } else if (alphabet == 'B') {
            System.out.println("Bombay");
        } else if (alphabet == 'C') {
            System.out.println("Canada");
        } else if (alphabet == 'D') {
            System.out.println("Delhi");
        } else if (alphabet == 'E') {
            System.out.println("England");
        } else if (alphabet == 'F') {
            System.out.println("France");
        } else {
            System.out.println("Invalid entry");
        }
    }


}
