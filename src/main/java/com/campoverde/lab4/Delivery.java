/** Project: Lab 4 - Pizza Web Service
 * Purpose Details: Represents delivery details for a pizza order.
 * Course: IST 311 / Web Services Lab
 * Author: Marco Campoverde
 */

package com.campoverde.lab4;

public class Delivery {

    /** Delivery driver name. */
    private String driver;

    /** Estimated delivery time in minutes. */
    private int etaMinutes;

    public Delivery(String driver, int etaMinutes) {
        this.driver = driver;
        this.etaMinutes = etaMinutes;
    }

    public String getDriver() { return driver; }
    public void setDriver(String driver) { this.driver = driver; }

    public int getEtaMinutes() { return etaMinutes; }
    public void setEtaMinutes(int etaMinutes) { this.etaMinutes = etaMinutes; }
}
