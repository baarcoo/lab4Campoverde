/** Project: Lab 4 - Pizza Web Service
 * Purpose Details: Represents a customer's delivery address.
 * Course: IST 311 / Web Services Lab
 * Author: Marco Campoverde
 */

package com.campoverde.lab4;

public class Address {

    /** Street address. */
    private String street;

    /** City. */
    private String city;

    /** State. */
    private String state;

    /** ZIP code. */
    private String zip;

    public Address(String street, String city, String state, String zip) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zip = zip;
    }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getZip() { return zip; }
    public void setZip(String zip) { this.zip = zip; }
}
