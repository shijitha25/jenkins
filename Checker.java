import java.util.Scanner;

public class Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your roll number: ");
        String rollNo = sc.nextLine();

        // Ask the user for the order status
        System.out.print("Enter your order status (shipped, delivered, cancelled, processing): ");
        String status = sc.nextLine().toLowerCase();  // convert to lowercase for easy comparison
         System.out.println("Name     : " + name);
        System.out.println("Roll No  : " + rollNo);

        // Check status and display appropriate message
        if (status.equals("shipped")) {
            System.out.println("Your order has been shipped and is on the way!");
        } else if (status.equals("delivered")) {
            System.out.println("Your order has been delivered. Enjoy your product!");
        } else if (status.equals("cancelled")) {
            System.out.println("Your order was cancelled. Contact support if this is unexpected.");
        } else if (status.equals("processing")) {
            System.out.println("Your order is being processed. Please wait.");
        } else {
            System.out.println("Invalid status. Please check again.");
        }
        sc.close();
    }
}
