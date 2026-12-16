import java.util.Scanner;
public class array {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int balance[] = new int[15];

        System.out.println("BANK BALANCE CHECK");

        for (int i = 0; i < 15; i++) {
            System.out.print("Enter Day " + (i + 1) + " Balance: ");
            balance[i] = sc.nextInt();
        }

        System.out.println("\nBALANCE REPORT");
        System.out.printf("%-10s %-15s %-15s%n",
                "Day", "Balance", "Status");

        for (int i = 0; i < 15; i++) {
            if (balance[i] > 5000) {
                System.out.printf("%-10d %-15d %-15s%n",
                        (i + 1), balance[i], "Above 5000");
            }
        }

        sc.close();
    }
}