// Program to store numbers in array up to 10 or until user enters 0 or negative, then show sum
import java.util.Scanner;

class ArraySumLimit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] arr = new double[10];
        double total = 0.0;
        int index = 0;
        while (true) {
            if (index == 10) break;
            System.out.print("Enter a number (0 or negative to stop): ");
            double num = sc.nextDouble();
            if (num <= 0) break;
            arr[index] = num;
            index++;
        }
        for (int i = 0; i < index; i++) {
            total += arr[i];
        }
        System.out.println("Total sum = " + total);
        sc.close();
    }
}