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
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class SimpleHttpServer {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
        server.createContext("/hello", new MyHandler());
        server.setExecutor(null); // creates a default executor
        System.out.println("Server running on port 8000...");
        server.start();
    }

    static class MyHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {

            // Read JSON sent by the client
            BufferedReader reader = new BufferedReader(new InputStreamReader(exchange.getRequestBody()));
            StringBuilder jsonBuilder = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                jsonBuilder.append(line);
            }

            String json = jsonBuilder.toString();
            System.out.println("Received JSON: " + json);

            // Convert JSON into PizzaOrder object
            Gson gson = new Gson();
            PizzaOrder order = gson.fromJson(json, PizzaOrder.class);

            // Print fields to console
            System.out.println("---- Pizza Order Received ----");
            System.out.println("Size: " + order.getSize());
            System.out.println("Crust: " + order.getCrust());
            System.out.println("Toppings: " + order.getToppings());
            System.out.println("Price: " + order.getPrice());
            System.out.println("--------------------------------");

            // Send a response back to the client
            String response = "Pizza order received!";
            exchange.sendResponseHeaders(200, response.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }
}
