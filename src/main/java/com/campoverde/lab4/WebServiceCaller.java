/** Project: Lab 4 - Pizza Web Service
 * Purpose Details: Represents a pizza order object to be serialized into JSON.
 * Course: IST 311 / Web Services Lab
 * Author: Marco Campoverde
 * Date Developed: 6/12/2026
 * Last Date Changed: 6/14/2026
 * Rev: 6/14/2026
 */

package com.campoverde.lab4;

import com.google.gson.Gson;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class WebServiceCaller {
    public static void main(String[] args) {
        try {
            URL url = new URL("http://localhost:8000/hello");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            // Use POST so we can send JSON
            con.setRequestMethod("POST");
            con.setDoOutput(true);
            con.setRequestProperty("Content-Type", "application/json");

            // Create PizzaOrder object
            PizzaOrder order = new PizzaOrder("Large", "Thin", "Pepperoni", 19.99);

            // Convert to JSON
            Gson gson = new Gson();
            String json = gson.toJson(order);

            // Send JSON to server
            OutputStream os = con.getOutputStream();
            os.write(json.getBytes());
            os.flush();
            os.close();

            // Print response code
            int responseCode = con.getResponseCode();
            System.out.println("Response Code: " + responseCode);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
