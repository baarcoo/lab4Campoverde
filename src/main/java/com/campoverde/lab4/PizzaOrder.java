/** Project: Lab 4 - Pizza Web Service
 * Purpose Details: Represents a pizza order object to be serialized into JSON.
 * Course: IST 311 / Web Services Lab
 * Author: Marco Campoverde
 * Date Developed: 6/12/2026
 * Last Date Changed: 6/14/2026
 * Rev: 6/14/2026
 */

package com.campoverde.lab4;

/**
 * Represents a pizza order with size, crust, toppings, and price.
 */
public class PizzaOrder {

    /**
     * The size of the pizza.
     */
    private String size;

    /**
     * The crust type of the pizza.
     */
    private String crust;

    /**
     * The toppings included on the pizza.
     */
    private String toppings;

    /**
     * The total price of the pizza.
     */
    private double price;

    /**
     * Creates a new PizzaOrder object.
     *
     * @param size     The size of the pizza.
     * @param crust    The crust type.
     * @param toppings The toppings.
     * @param price    The total price.
     */
    public PizzaOrder(String size, String crust, String toppings, double price) {
        this.size = size;
        this.crust = crust;
        this.toppings = toppings;
        this.price = price;
    }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public String getCrust() { return crust; }
    public void setCrust(String crust) { this.crust = crust; }

    public String getToppings() { return toppings; }
    public void setToppings(String toppings) { this.toppings = toppings; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}

