import java.util.Scanner;

public class Programme9_SwitchAlpha {
    /**
     * Input any alphabet from “A" to “F” and print their city name accordingly (use switch) if
     * any other alphabet should be invalid entry
     */
    public static void main(String[] args) {
        Scanner a1 = new Scanner(System.in);

        System.out.print("Enter Alphabet from A to F: ");
        char letter = a1.next().charAt(0);
        a1.close();
        city(letter);   // calling

    }

    public static void city(char alphabet) {
        switch (alphabet) { // Convert to uppercase to handle both cases
            case 'A':
                System.out.println("A = Ahmedabad");
                break;
            case 'B':
                System.out.println("B = Bombay");
                break;
            case 'C':
                System.out.println("C = Canada");
                break;
            case 'D':
                System.out.println("D = Delhi");
                break;
            case 'E':
                System.out.println("E = England");
                break;
            case 'F':
                System.out.println("F = France");
                break;
            default:
                System.out.println("Default");
        }
    }
}
