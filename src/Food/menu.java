package Food;

import java.util.HashMap;
import java.util.Map;

public class menu {
    private Map<Integer, FoodItem> items;  // Stores food items with their IDs

    public menu() {
        items = new HashMap<>();
    }

    // Method to add a food item to the menu
    public void addItem(FoodItem item) {
        items.put(item.getId(), item);
    }

    // Method to get a food item by its ID
    public FoodItem getItem(int id) {
        return items.get(id);
    }

    // Method to display the entire menu
    public void displayMenu() {
        if (items.isEmpty()) {
            System.out.println("Menu is empty.");
        } else {
            System.out.println("Menu:");
            for (FoodItem item : items.values()) {
                System.out.println(item);
            }
        }
    }

    // Method to display available food categories
    public void displayCategories() {
        System.out.println("Food Categories:");
        System.out.println("1. Appetizers");
        System.out.println("2. Main Courses");
        System.out.println("3. Desserts");
    }
}
