
package com.sqelab.lab05;

import java.util.HashMap;
import java.util.Map;

public class shoppingcart {

    private static class Item {
        int price;
        int quantity;

        Item(int price, int quantity) {
            this.price = price;
            this.quantity = quantity;
        }
    }

    private Map<String, Item> items = new HashMap<>();
    private int discountPercent = 0;

    // Add an item to the cart
    public void addItem(String name, int price, int quantity) {

        if (name == null || name.trim().isEmpty()
                || price <= 0 || quantity <= 0) {
            throw new IllegalArgumentException("Invalid item details");
        }

        if (items.containsKey(name)) {
            items.get(name).quantity += quantity;
        } else {
            items.put(name, new Item(price, quantity));
        }
    }

    // Calculate total after discount
    public int getTotal() {

        int subtotal = 0;

        for (Item item : items.values()) {
            subtotal += item.price * item.quantity;
        }

        return subtotal - (subtotal * discountPercent / 100);
    }

    // Apply discount between 0 and 50 percent
    public void applyDiscount(int percent) {

        if (percent < 0 || percent > 50) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 50");
        }

        discountPercent = percent;
    }

    // Remove an item from the cart
    public boolean removeItem(String name) {
        return items.remove(name) != null;
    }

    // Get total quantity of all items
    public int getItemCount() {

        int count = 0;

        for (Item item : items.values()) {
            count += item.quantity;
        }

        return count;
    }
}
