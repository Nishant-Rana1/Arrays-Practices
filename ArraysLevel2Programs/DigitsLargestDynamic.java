// Program to store digits of a number in a dynamically resized array and find largest and 2nd largest digit
import java.util.Scanner;

class DigitsLargestDynamic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int size = 5;
        int[] digits = new int[size];
        int index = 0;
        while (num > 0) {
            if (index == size) {
                size *= 2;
                int[] temp = new int[size];
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }
            digits[index++] = num % 10;
            num /= 10;
        }
        int largest = digits[0], second = -1;
        for (int i = 1; i < index; i++) {
            if (digits[i] > largest) {
                second = largest;
                largest = digits[i];
            } else if (digits[i] > second && digits[i] != largest) {
                second = digits[i];
            }
        }
        System.out.println("Largest digit = " + largest);
        System.out.println("Second largest digit = " + second);
        sc.close();
    }
}