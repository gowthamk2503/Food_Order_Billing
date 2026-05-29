import java.util.ArrayList;
import java.util.List;

// Order class
class Order {
    private int orderId;
    private Customer customer;
    private List<FoodItem> items = new ArrayList<>();
    private double discount;

    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
    }

    public void addItem(FoodItem item) {
        items.add(item);
    }

    // Method to calculate the total
    public double calculateTotal() {
        double total = 0;
        for (FoodItem item : items) {
            total += item.getPrice();
        }
        return total - (total * discount / 100);  // Apply discount if any
    }

    // getAmount method to return the calculated total
    public double getAmount() {
        return calculateTotal();  // Calls calculateTotal() to return the total amount
    }

    public void printReceipt() {
        System.out.println("Receipt for Order #" + orderId);
        for (FoodItem item : items) {
            System.out.println(item);
        }
        System.out.println("Total: $" + calculateTotal());
    }

    public Customer getCustomer() {
        return customer;
    }
}
