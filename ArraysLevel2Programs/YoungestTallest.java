// Program to find youngest and tallest among 3 friends
import java.util.Scanner;

class YoungestTallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ages = new int[3];
        int[] heights = new int[3];
        String[] names = {"Amar", "Akbar", "Anthony"};
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = sc.nextInt();
            System.out.print("Enter height of " + names[i] + ": ");
            heights[i] = sc.nextInt();
        }
        int minAge = ages[0], youngestIndex = 0;
        int maxHeight = heights[0], tallestIndex = 0;
        for (int i = 1; i < 3; i++) {
            if (ages[i] < minAge) {
                minAge = ages[i];
                youngestIndex = i;
            }
            if (heights[i] > maxHeight) {
                maxHeight = heights[i];
                tallestIndex = i;
            }
        }
        System.out.println("Youngest is " + names[youngestIndex] + " with age " + minAge);
        System.out.println("Tallest is " + names[tallestIndex] + " with height " + maxHeight);
        sc.close();
    }
}