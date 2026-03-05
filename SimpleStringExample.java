import java.util.Scanner;

public class SimpleStringExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Ask user to enter a string
            System.out.print("Enter a string: ");
            String text = sc.nextLine();

            // Try to get a character at a given index
            System.out.print("Enter index to get character: ");
            int index = sc.nextInt();
            char ch = text.charAt(index); // may throw exception
            System.out.println("Character at index " + index + " is: " + ch);

            // Try to get a substring from the string
            System.out.print("Enter start index for substring: ");
            int start = sc.nextInt();
            System.out.print("Enter end index for substring: ");
            int end = sc.nextInt();
            String sub = text.substring(start, end); // may throw exception
            System.out.println("Substring is: " + sub);

        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: You entered an invalid index!");
        }

        sc.close();
    }
}
