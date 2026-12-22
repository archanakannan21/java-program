import java.util.Scanner;
class FixedDeposit {
    String name;
    int amount;
    int duration;
    double interest;
    double maturity;
    FixedDeposit(String name, int amount, int duration) {
        this.name = name;
        this.amount = amount;
        this.duration = duration;
        switch (duration) {
            case 1:
                interest = 6;
                break;
            case 2:
                interest = 7;
                break;
            case 3:
                interest = 8;
                break;
            default:
                interest = 0;
        }
        maturity = amount +
                (amount * interest * duration) / 100;
    }
    void display() {
        System.out.println("FD Created Successfully");
        System.out.println("Customer: " + name);
        System.out.println("Deposit: " + amount);
        System.out.println("Interest: " + interest + "%");
        System.out.println("Duration: " + duration);
        System.out.println("Maturity Amount: " + maturity);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("WELCOME TO BANK FD SYSTEM");
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        System.out.println("1. Create FD");
        System.out.println("2. Withdraw FD");
        System.out.println("3. Exit");
        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Enter Deposit Amount: ");
                int amount = sc.nextInt();
                if (amount > 1000) {
                    System.out.println("Select Duration");
                    System.out.println("1. 1 Year");
                    System.out.println("2. 2 Years");
                    System.out.println("3. 3 Years");
                    int duration = sc.nextInt();
                    if (duration >= 1 && duration <= 3) {
                        FixedDeposit fd =
                            new FixedDeposit(name, amount, duration);
                        fd.display();
                    } else {
                        System.out.println("Invalid Duration");
                    }
                } else {
                    System.out.println("Minimum Deposit Must Be Above 1000");
                }
                break;
            case 2:
                System.out.println("No Existing FD Found");
                break;
            case 3:
                System.out.println("Thank You!");
                break;
            default:
                System.out.println("Invalid Choice");
        }
        sc.close();
    }
}



