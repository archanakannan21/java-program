import java.util.Scanner;
class CardPay {
    double amount;
    CardPay(double amount) {
        this.amount = amount;
    }
    void payment() {
        double charge = amount * 2 / 100;
        double total = amount + charge;
        System.out.println("Card Payment");
        System.out.println("Charge: " + charge);
        System.out.println("Total Amount: " + total);
    }
}
class UPI extends CardPay {
    UPI(double amount) {
        super(amount);
    }
    void payment() {
        double charge = amount * 1 / 100;
        double total = amount + charge;
        System.out.println("UPI Payment");
        System.out.println("Charge: " + charge);
        System.out.println("Total Amount: " + total);
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter payment amount: ");
        double amount = sc.nextDouble();
        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.print("Choose payment method: ");
        int choice = sc.nextInt();
        if (choice == 1) {
            UPI u = new UPI(amount);
            u.payment();
        }
        else if (choice == 2) {
            CardPay c = new CardPay(amount);
            c.payment();
        }
        else {
            System.out.println("Invalid Choice");
        }
        sc.close();
    }
}
