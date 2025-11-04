import java.util.Scanner;

/**
 * Write a program that tells us input value is number or an alphabet or symbol.
 */

public class Programme12_NumAlphaSymbol {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("Enter any value: ");
        char ch = n.next().charAt(0);
        n.close();
        value(ch);
    }

    public static void value(char ch) {

        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            System.out.println(ch + " is an Alphabet.");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println(ch + " is a Number.");
        } else {
            System.out.println(ch + " is a Symbol.");
        }
    }
}
    


