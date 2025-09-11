// Program to calculate percentage and grade of students in 3 subjects using 2D array
import java.util.Scanner;

class MarksGrade2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        double[][] data = new double[n][4];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i+1) + " in Physics: ");
            data[i][0] = sc.nextDouble();
            System.out.print("Enter marks of student " + (i+1) + " in Chemistry: ");
            data[i][1] = sc.nextDouble();
            System.out.print("Enter marks of student " + (i+1) + " in Maths: ");
            data[i][2] = sc.nextDouble();
            data[i][3] = (data[i][0] + data[i][1] + data[i][2]) / 3.0;
        }
        for (int i = 0; i < n; i++) {
            System.out.print("Student " + (i+1) + " Percentage = " + data[i][3] + " Grade = ");
            if (data[i][3] >= 90) System.out.println("A");
            else if (data[i][3] >= 75) System.out.println("B");
            else if (data[i][3] >= 50) System.out.println("C");
            else System.out.println("F");
        }
        sc.close();
    }
}