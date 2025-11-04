import java.util.Scanner;

public class Programme4_DaysInMonth {
    /**
     * Write a method isLeapYear with a parameter of type int named year.
     * The parameter needs to be greater than or equal to 1 and less than or equal to 9999.
     * If the parameter is not in that range return false.
     * Otherwise, if it is in the valid range, calculate if the year is a leap year and return true if it is, otherwise return false.
     * A year is a leap year if it is divisible by 4 but not by 100, or it is divisible by 400.
     * Example of input/Output:
     * isLeapYear(-1600);   should return false since the parameter is not in the range(1-9999)
     * isLeapYear(1600); should return true since 1600 is a leap year
     * isLeapYear(2017);  should return false since 2017 is not a leap year
     * isLeapYear(2000);should return true because 2000 is a leap year Write another method getDaysInMonth with two parameter month and year.
     * Both of type int. If parameter month is < 1 or >12 return -1. If parameter year is <1 or >9999 than return -1.
     * This method needs to return the number of days in the month.
     * Be careful about leap years they have 29 days in month 2 (February).
     * You should check if the year is a leap year using the method isLeapYear describe above.
     *Example of input/Output:
     * getDaysInMonth(1, 2020);  should return 31 since January has 31 days.
     * getDaysInMonth(2, 2020);  should return 29 since February has 29 days in a year and 2020 is a leap year.
     * getDaysInMonth(2, 2018);  should return 28 since February has 28 days if it’s not a leap year and 2018 is not a leap year.
     * getDaysInMonth(-1, 2020); should return -1 since the parameter month is invalid.
     * getDaysInMonth(1, -2020); should return -1 since the parameter year is outside the range of 1 to  9999
     */
    public static void main(String[] args) {

        // Scanner
        Scanner dm = new Scanner(System.in);

        // Prompt user for year
        System.out.println("Enter year: ");
        int y =dm.nextInt();

        // Prompt user for month number
        System.out.println("Enter Month (in number): ");
        int month = dm.nextInt();

        // Display whether the entered year is a leap year
        System.out.println("Is it leap year? " + isLeapYear(y));

        // Display number of days in the entered month and year
        System.out.println("Number of days in month: " + getDaysInMonth(month, y));

        System.out.println(isLeapYear(-1600)); // false → invalid year
        System.out.println(isLeapYear(1600));  // true  → leap year
        System.out.println(isLeapYear(2017));  // false → not a leap year
        System.out.println(isLeapYear(2000));  // true  → leap year

        System.out.println(getDaysInMonth(1, 2020));  // 31 → January
        System.out.println(getDaysInMonth(2, 2020));  // 29 → February in leap year
        System.out.println(getDaysInMonth(2, 2018));  // 28 → February in non-leap year
        System.out.println(getDaysInMonth(-1, 2020)); // -1 → invalid month
        System.out.println(getDaysInMonth(1, -2020)); // -1 → invalid year
    }

    public static boolean isLeapYear(int year) {
        // Check if year is in the valid range
        if (year >= 1 && year <= 9999) {
            // Check leap year conditions
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                return true;
            } else {
                return false;
            }
        } else {
            // Invalid year
            return false;
        }
    }
    public static int getDaysInMonth(int month, int year) {

        // Validate month and year range
        if (month < 1 || month > 12 || year < 1 || year > 9999) {
            return -1; // Invalid input
        }

        //switch statement
        switch (month) {
            case 1:  // January
                return 31;
            case 2:  // February
                if (isLeapYear(year)) {
                    return 29;
                } else {
                    return 28;
                }
            case 3:  // March
                return 31;
            case 4:  // April
                return 30;
            case 5:  // May
                return 31;
            case 6:  // June
                return 30;
            case 7:  // July
                return 31;
            case 8:  // August
                return 31;
            case 9:  // September
                return 30;
            case 10: // October
                return 31;
            case 11: // November
                return 30;
            case 12: // December
                return 31;
            default:
                return -1;
        }
    }

}
