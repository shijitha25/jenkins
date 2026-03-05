import java.util.Scanner;

public class LibraryFineCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask the user how many days the book is late
        System.out.print("Enter number of days the book is late: ");
        int daysLate = sc.nextInt();
        int fine = 0;

        if (daysLate <= 0) {
            fine = 0;
        } else if (daysLate <= 5) {
            fine = daysLate * 2;
        } else if (daysLate <= 10) {
            fine = daysLate * 3;
        } else {
            fine = 50;
        }

        // Display the fine
        System.out.println("The fine is: $" + fine);
        sc.close();
    }
}
