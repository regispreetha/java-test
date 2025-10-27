import java.util.Arrays;
import java.util.Scanner;

public class NumberSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[15];
        
        // Input 15 numbers
        System.out.println("Enter 15 numbers:");
        for (int i = 0; i < 15; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        // Sort the numbers using Arrays.sort()
        Arrays.sort(numbers);
        
        // Print the sorted numbers
        System.out.println("\nNumbers in sorted order:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        
        scanner.close();
    }
}