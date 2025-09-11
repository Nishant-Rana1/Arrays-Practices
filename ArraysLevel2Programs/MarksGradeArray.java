// Program to calculate percentage and grade of students in 3 subjects
import java.util.Scanner;

class MarksGradeArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[][] marks = new int[n][3];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i+1) + " in Physics: ");
            marks[i][0] = sc.nextInt();
            System.out.print("Enter marks of student " + (i+1) + " in Chemistry: ");
            marks[i][1] = sc.nextInt();
            System.out.print("Enter marks of student " + (i+1) + " in Maths: ");
            marks[i][2] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            double percent = total / 3.0;
            System.out.print("Student " + (i+1) + " Percentage = " + percent + " Grade = ");
            if (percent >= 90) System.out.println("A");
            else if (percent >= 75) System.out.println("B");
            else if (percent >= 50) System.out.println("C");
            else System.out.println("F");
        }
        sc.close();
    }
}