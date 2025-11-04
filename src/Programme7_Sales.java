import java.util.Scanner;

public class Programme7_Sales {
    /**
     * Write a java program input sales id, seller's name, sales amount, and salary basic and
     * then fined this sales
     * Commission
     *     Sales amount >= 50,000 35%
     *     Sales amount >= 30,000 20%
     * >= 20,000 10%
     * >= 10,000 5%
     * < 10,000 2%
     */
    public static void commission(int salesId, String sellerName, double salesAmount, double basicSalary) {

        double commission;

        if (salesAmount >= 50000) {                          //If Else statement
            commission = salesAmount * 35;
        } else if (salesAmount >= 30000) {
            commission = salesAmount * 20;
        } else if (salesAmount >= 20000) {
            commission = salesAmount * 10;
        } else if (salesAmount >= 10000) {
            commission = salesAmount * 5;
        } else {
            commission = salesAmount * 2;
        }

        // Display
        System.out.println("Report");
        System.out.println("Sales ID       : " + salesId);
        System.out.println("Seller Name    : " + sellerName);
        System.out.println("Basic Salary   : " + basicSalary);
        System.out.println("Sales Amount   : " + salesAmount);
        System.out.println("Commission Earned: " + commission);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Sales ID: ");
        int salesId = input.nextInt();

        input.nextLine();
        System.out.print("Enter Seller's Name: ");
        String name = input.nextLine();

        System.out.print("Enter Sales Amount: ");
        double amount = input.nextDouble();

        System.out.print("Enter Basic Salary: ");
        double salary = input.nextDouble();

        commission(salesId, name, amount, salary);

        input.close();
    }
}

