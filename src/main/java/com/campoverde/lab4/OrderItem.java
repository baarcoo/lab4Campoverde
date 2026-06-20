/** Project: Lab 4 - Pizza Web Service
 * Purpose Details: Represents an item in a pizza order.
 * Course: IST 311 / Web Services Lab
 * Author: Marco Campoverde
 */

package com.campoverde.lab4;

public class OrderItem {

    /** The name of the item (e.g., "Large Pepperoni Pizza"). */
    private String itemName;

    /** Quantity ordered. */
    private int quantity;

    /** Price per item. */
    private double price;

    public OrderItem(String itemName, int quantity, double price) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
