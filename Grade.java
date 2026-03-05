import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get student name and roll number
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your roll number: ");
        String rollNo = sc.nextLine();

        // Ask the user to enter marks
        System.out.print("Enter your marks (0-100): ");
        int marks = sc.nextInt();

        // Display student info
        System.out.println("\n--- Student Details ---");
        System.out.println("Name     : " + name);
        System.out.println("Roll No  : " + rollNo);

        // Determine the grade
        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade    : A");
        } else if (marks >= 75 && marks <= 89) {
            System.out.println("Grade    : B");
        } else if (marks >= 60 && marks <= 74) {
            System.out.println("Grade    : C");
        } else if (marks >= 40 && marks <= 59) {
            System.out.println("Grade    : D");
        } else {
            System.out.println("Invalid marks. Please enter a value between 0 and 100.");
        }

        sc.close();
    }
}

