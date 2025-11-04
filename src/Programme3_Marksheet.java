import java.util.Scanner;

public class Programme3_Marksheet {
/**
 * Write a java program to input student Name, roll No, and three subjects Math, Science and
 * English marks (marks is between 0 to 100 and if it is out of range print error message “Invalid
 * Input, Marks should between 0 to 100”) and find out total, percentage and result.
 *  If he is pass or fail on basis of percentage (pass>=35) and also give them grade if %> = 80 A+,
 * %> = 60 A, %> = 50 B, %> = 35 C And print Mark Sheet in following format
 */
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // Input: Student details and marks
    System.out.println("Enter Student name: ");
    String studentName = sc.nextLine();

    System.out.println("Enter Roll number: ");
    int rollNumber = sc.nextInt();

    System.out.println("Enter marks for Math: ");
    int mathMarks = sc.nextInt();

    System.out.println("Enter marks for Science: ");
    int scienceMarks = sc.nextInt();

    System.out.println("Enter marks for English: ");
    int englishMarks = sc.nextInt();

    // Create object of Program3_MarkSheet to access instance methods
    Programme3_Marksheet ms = new Programme3_Marksheet();

    // Call totalMarks() to calculate and display the mark sheet
    int totalOfMarks = ms.totalMarks(studentName, rollNumber, mathMarks, scienceMarks, englishMarks);

    sc.close(); // Close Scanner to avoid resource leak
}
    public int totalMarks(String stuName, int stuRoll, int math, int science, int english) {
        int total = 0;

        // Validate if all marks are within range 0–100
        if ((math <= 100 && math >= 0) && (science <= 100 && science >= 0) && (english <= 100 && english >= 0)) {

            // Calculate total and percentage
            total = math + science + english;
            double per = percentage(total);

            // Display calculated values
            System.out.println("Total : " + total);
            System.out.println("Percentage: " + per);
            System.out.println("Result: " + result(per));
            System.out.println("Grade: " + Grade(per));

            // Print formatted mark sheet
            System.out.println("_________________________________________");
            System.out.println("|                                       |");
            System.out.println("|              MARK SHEET               |");
            System.out.println("|_______________________________________|");
            System.out.println("| Name         : " + stuName);
            System.out.println("| Roll No      : " + stuRoll);
            System.out.println("|_______________________________________|");
            System.out.println("| Subjects     :     Marks              |");
            System.out.println("|_______________________________________|");
            System.out.println("| Math         :     " + math +        "|");
            System.out.println("| Science      :     " + science +     "|");
            System.out.println("| English      :     " + english +     "|");
            System.out.println("|_______________________________________|");
            System.out.println("| Total        :     " + total +       "|");
            System.out.println("| Percentage   :     " + per +         "|");
            System.out.println("| Result       :     " + result(per));
            System.out.println("| Grade        :     " + Grade(per));
            System.out.println("|_______________________________________|");

        } else {
            // If marks are not valid, print an error message
            System.out.println("Invalid Input, Marks should be between 0 to 100");
        }
        return total;
    }
    public double percentage(int totalSum) {
        return totalSum * 100 / 300;
    }
    public String result(double percentResult) {
        String res;
        if (percentResult >= 35) {
            res = "Pass";
        } else {
            res = "Fail";
        }
        return res;
    }
    public String Grade(double percent) {
        String grade = "";
        if (percent >= 80) {
            grade = "A+";
        } else if (percent >= 60) {
            grade = "A";
        } else if (percent >= 50) {
            grade = "B";
        } else if (percent >= 35) {
            grade = "C";
        }
        return grade;
    }




}
