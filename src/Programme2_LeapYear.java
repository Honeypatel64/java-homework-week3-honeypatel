import java.time.Year;
import java.util.Scanner;

public class Programme2_LeapYear {
    /**
     * Write a java program to input any year like (ex.2007) and find out if it is leap year or
     not?
     */
    public static void method(int year){

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }

    }
    public static void main(String[] args) {
        Scanner l = new Scanner(System.in);

        System.out.println("Enter a year ");
        int year = l.nextInt();
        method(year);

        l.close();

    }
}
