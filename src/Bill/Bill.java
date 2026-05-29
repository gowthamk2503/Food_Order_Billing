package Bill;

import java.util.List;
import Food.FoodItem;

class Bill {
    private int billId;
    private Order order;
    private boolean isPaid;

    public Bill(int billId, Order order) {
        this.billId = billId;
        this.order = order;
        this.isPaid = false;
    }

    public boolean isPaid() { 
        return isPaid; 
    }

    public void payBill() { 
        isPaid = true; 
    }

    public void printReceipt() {
        System.out.println("Receipt for Order #" + order.getOrderId());
        for (FoodItem item : order.getItems()) {
            System.out.println(item.getName() + " - $" + item.getPrice());
        }
        System.out.println("Total: $" + order.calculateTotal());
        if (isPaid) {
            System.out.println("Status: Paid");
        } else {
            System.out.println("Status: Unpaid");
        }
    }
}
