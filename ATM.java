import java.util.Scanner;
class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] name = {"Hema", "Logisha", "Priya"};
        int[] id = {101, 102, 103};
        double[] balance = {5000, 8000, 6000};
        System.out.print("Select Customer (1-3): ");
        int choice = sc.nextInt();
        if (choice >= 1 && choice <= 3) {
            int i = choice - 1;
            System.out.println("Name: " + name[i]);
            System.out.println("ID: " + id[i]);
            System.out.println("Balance: " + balance[i]);
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            int option = sc.nextInt();
            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            if (option == 1 && amount > 0) {
                balance[i] += amount;
                System.out.println("Deposit Successful");
            }
            else if (option == 2 && amount > 0 &&
                     balance[i] - amount >= 1000) {
                balance[i] -= amount;
                System.out.println("Withdraw Successful");
            }
            else {
                System.out.println("Invalid Amount or Insufficient Balance");
            }

        } else {
            System.out.println("Invalid Customer");
        }
        System.out.println("\n--- ALL CUSTOMER BALANCE ---");
        for (int i = 0; i < 3; i++) {
            System.out.println("Name: " + name[i]);
            System.out.println("Balance: " + balance[i]);
            if (balance[i] < 1000) {
                System.out.println("Below Minimum Balance!");
            } else {
                System.out.println("Minimum Balance Maintained");
            }
        }
        sc.close();
    }
}
