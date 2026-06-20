/** Project: Lab 4 - Pizza Web Service
 * Purpose Details: Represents payment information for a pizza order.
 * Course: IST 311 / Web Services Lab
 * Author: Marco Campoverde
 */

package com.campoverde.lab4;

public class Payment {

    /** Payment method (e.g., "Credit Card", "Cash"). */
    private String method;

    /** Total amount paid. */
    private double amount;

    public Payment(String method, double amount) {
        this.method = method;
        this.amount = amount;
    }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}
