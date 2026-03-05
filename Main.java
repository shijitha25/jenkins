import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create array
        int[] arr = new int[5];

        // Input 5 values
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println("array"+arr[i]);
        }

        // Ask user for index to view
        System.out.print("Enter index (0 to 4) to view the value: ");
        int index = sc.nextInt();

        // Check if index is valid
        if (index >= 0 && index < 5) 
        {
            System.out.println("Value at index " + index + " is: " + arr[index]);
        } 
        else
         {
            System.out.println("Invalid index! Please enter a value between 0 and 4.");
        }

        sc.close();
    }
}