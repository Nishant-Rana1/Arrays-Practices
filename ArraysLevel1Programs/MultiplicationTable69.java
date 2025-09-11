// Program to print multiplication table of a number from 6 to 9 using array
import java.util.Scanner;

class MultiplicationTable69 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int[] results = new int[4];
        for (int i = 6; i <= 9; i++) {
            results[i - 6] = number * i;
        }
        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + results[i - 6]);
        }
        sc.close();
    }
}