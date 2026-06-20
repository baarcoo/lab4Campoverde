/** Project: Lab 4 - Pizza Web Service
 * Purpose Details: Represents a customer placing a pizza order.
 * Course: IST 311 / Web Services Lab
 * Author: Marco Campoverde
 * Date Developed: 6/20/2026
 * Last Date Changed: 6/20/2026
 * Rev: 1
 */

package com.campoverde.lab4;

public class Customer {

    /** The customer's full name. */
    private String name;

    /** The customer's phone number. */
    private String phone;

    /** The customer's delivery address. */
    private Address address;

    public Customer(String name, String phone, Address address) {
        this.name = name;
        this.phone = phone;
        this.address = address;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
}
