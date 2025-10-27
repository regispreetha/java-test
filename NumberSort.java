import java.util.Arrays;
import java.util.Scanner;

public class NumberSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[10];
        
        // Input 10 numbers
        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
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