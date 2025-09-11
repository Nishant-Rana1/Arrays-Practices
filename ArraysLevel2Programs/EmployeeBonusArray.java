// Program to calculate bonus of 10 employees and totals
import java.util.Scanner;

class EmployeeBonusArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] oldSalary = new double[10];
        double[] newSalary = new double[10];
        double[] bonus = new double[10];
        double totalOld = 0, totalNew = 0, totalBonus = 0;
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter old salary of employee " + (i + 1) + ": ");
            oldSalary[i] = sc.nextDouble();
            if (oldSalary[i] > 5000) {
                bonus[i] = oldSalary[i] * 0.05;
            } else {
                bonus[i] = oldSalary[i] * 0.10;
            }
            newSalary[i] = oldSalary[i] + bonus[i];
            totalOld += oldSalary[i];
            totalNew += newSalary[i];
            totalBonus += bonus[i];
        }
        System.out.println("\nOld Salary\tBonus\tNew Salary");
        for (int i = 0; i < 10; i++) {
            System.out.println(oldSalary[i] + "\t" + bonus[i] + "\t" + newSalary[i]);
        }
        System.out.println("\nTotal Old Salary = " + totalOld);
        System.out.println("Total Bonus = " + totalBonus);
        System.out.println("Total New Salary = " + totalNew);
        sc.close();
    }
}