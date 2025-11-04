import java.util.Scanner;

public class Programme5_SalarySlip {
    /**
     * WAP to input employee id, name, basic salary then find HRA, TA, DA, PF and
     * Gross salary HRA = basic salary 10%
     * DA = Basic salary 8% TA = Basic salary 9%
     * PF= Basic salary 20%
     * Gross salary = basic salary + HRA + TA + DA –PF
     * Print in following format
     * _______________________________
     * |   Salary Slip                |
     * |______________________________|
     * | Employee Id  : 2564          |
     * | Employee Name : Jay          |
     * |______________________________|
     * | Basic Salary : 25000.0       |
     * | HRA  10%     : 2500.0        |
     * |TA    8%      : 2250.0        |
     * | DA   9%      : 2000.0        |
     * |PF - 20&      : 5000.0        |
     * |______________________________|
     * | Gross Salary  : 26750.0      |
     * |==============================|
     */
    public static void main(String[] args) {
        // Scanner
        Scanner ss = new Scanner(System.in);

        // Take employee ID input
        System.out.println("Enter Employee id: ");
        int eid = ss.nextInt();

        // Take employee name input
        System.out.println("Enter Employee Name: ");
        String name = ss.next();

        // Take basic salary input
        System.out.println("Enter Basic salary: ");
        double basicSalary = ss.nextDouble();

        // Create an object to call non-static methods
        Programme5_SalarySlip obj = new Programme5_SalarySlip();

        // Calculate all allowances and deductions
        double hra = obj.calculateHra(basicSalary); // HRA = 10%
        double ta = obj.calculateTa(basicSalary);   // TA = 8%
        double da = obj.calculateDa(basicSalary);   // DA = 9%
        double pf = obj.calculatePf(basicSalary);   // PF = 20%
        double grossSal = obj.grossSalary(basicSalary, hra, ta, da, pf); // Gross Salary formula

        // Print calculated values
        System.out.println("Basic salary: " + basicSalary);
        System.out.println("HRA 10%: " + hra);
        System.out.println("TA 8%: " + ta);
        System.out.println("DA 9%: " + da);
        System.out.println("PF - 20%: " + pf);
        System.out.println("Gross Salary: " + grossSal);

        // Print formatted salary slip
        System.out.println(" ____________________________________");
        System.out.println("|           Salary Slip             |");
        System.out.println("|___________________________________|");
        System.out.println("| Employee Id    :               " + eid);
        System.out.println("| Employee Name  :              " + name);
        System.out.println("|___________________________________|");
        System.out.println("| Basic Salary   :               " + basicSalary);
        System.out.println("| HRA  10%       :               " + hra);
        System.out.println("| TA   8%        :               " + ta);
        System.out.println("| DA   9%        :               " + da);
        System.out.println("| PF  -20%       :               " + pf);
        System.out.println("|___________________________________|");
        System.out.println("| Gross Salary   :           " + grossSal);
        System.out.println("|===================================|");

        ss.close();
    }

    public double calculateHra(double salary) {
        double hra = salary / 10;  // 10% of basic salary
        return hra;
    }

    public double calculateTa(double salary) {
        double ta = salary * 0.08;  // 8% of basic salary
        return ta;
    }

    public double calculateDa(double salary) {
        double da = salary * 0.09;  // 9% of basic salary
        return da;
    }

    public double calculatePf(double salary) {
        double pf = salary * 0.20;  // 20% of basic salary
        return pf;
    }

    public double grossSalary(double basicSalary, double hRa, double tA, double dA, double pF) {
        double gs = basicSalary + hRa + tA + dA - pF;
        return gs;
    }

}
