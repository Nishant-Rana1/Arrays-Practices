// Program to calculate BMI of persons using 2D array
import java.util.Scanner;

class BMIPerson2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int n = sc.nextInt();
        double[][] data = new double[n][3];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter weight (kg) of person " + (i+1) + ": ");
            data[i][0] = sc.nextDouble();
            System.out.print("Enter height (m) of person " + (i+1) + ": ");
            data[i][1] = sc.nextDouble();
            data[i][2] = data[i][0] / (data[i][1] * data[i][1]);
        }
        for (int i = 0; i < n; i++) {
            System.out.print("Person " + (i+1) + " BMI = " + data[i][2] + " ");
            if (data[i][2] < 18.5) System.out.println("(Underweight)");
            else if (data[i][2] < 24.9) System.out.println("(Normal)");
            else if (data[i][2] < 29.9) System.out.println("(Overweight)");
            else System.out.println("(Obese)");
        }
        sc.close();
    }
}