class Restaurant {
    String customerName;
    int tableNo;
    int no_Of_Person;
    int advanceAmount;

    public Restaurant(String customerName, int tableNo, int no_Of_Person, int advanceAmount) {
        this.customerName = customerName;
        this.tableNo = tableNo;
        this.no_Of_Person = no_Of_Person;
        this.advanceAmount = advanceAmount;
    }

    void displayBooking() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Table No: " + tableNo);
        System.out.println("No of Persons: " + no_Of_Person);
        System.out.println("Advance Amount: " + advanceAmount);

        if (advanceAmount >= 500) {
            System.out.println("Table Reserved Successfully!");
        } else {
            System.out.println("You have to pay 500 or above to book the table");
        }
    }
}
public class RestaurantBooking {
    public static void main(String[] args) {
        Restaurant customer = new Restaurant("Achu", 80, 10, 500);
        customer.displayBooking();
    }
}
          
