package Task2;

import java.util.HashMap;

public class ShoppingCart {
    private final HashMap<String, Double> cartItems = new HashMap<>();


    public void addItem(String itemName, Double price) {
        if (cartItems.containsKey(itemName)) {
            return;
        } try {
            cartItems.put(itemName, price);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void removeItem(String itemName) {
        if (!cartItems.containsKey(itemName)) {
            return;
        }
         cartItems.remove(itemName);
    }

    public int getItemCount() {
        return cartItems.size();
    }

    public double calculateTotal() {
        if (cartItems.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (double price : cartItems.values()) {
            total += price;
        } return total;
    }
}
