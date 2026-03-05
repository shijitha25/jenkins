import java.util.Scanner;

public class Calculator {
    public Calculator() {
    }

    public static void main(String[] var0) {
        Scanner var5 = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String var1 = var5.nextLine();
        System.out.print("Enter your roll number: ");
        String var2 = var5.nextLine();
        System.out.print("Enter number of days the book is late: ");
        int var6 = var5.nextInt();
        int var4;

        System.out.println("Name     : " + var1);
        System.out.println("Roll No  : " + var2);

        if (var6 <= 0) {
            var4 = 0;
        } else if (var6 <= 5) {
            var4 = var6 * 2;
        } else if (var6 <= 10) {
            var4 = var6 * 3;
        } else {
            var4 = 50;
        }

        System.out.println("The fine is: $" + var4);
        var5.close();
    }
}

