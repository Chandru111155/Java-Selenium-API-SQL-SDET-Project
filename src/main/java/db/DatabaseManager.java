package db;

import data.Order;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class DatabaseManager {

    //Define the file path for mock DB
    private static final String DB_FILE_PATH = "src/main/resources/orders.txt";

    //Path to the mock "table" file
    private void insertNewOrder(Order order) {
        try (FileWriter fw = new FileWriter(DB_FILE_PATH, true);
        //'true' enables appending
             PrintWriter pw = new PrintWriter(fw)){

            //Append the new order record as a new line
            pw.println(order.toRecordString());
            System.out.println("DB Manager: Simulated INSERT for OrderID" + order.orderId);
        }catch (IOException e){
            System.err.println("Error simulating DB insertion: " + e.getMessage());
        }
    }
    //---2. SIMULATE SELECT (Reading/Verification)---
    public boolean selectOrderExists(int orderId){
        String searchString = String.valueOf(orderId) + ";"; //Eg., "12345,"

        try (Stream<String> lines = Files.lines(Paths.get(DB_FILE_PATH))){
            //Check if any line in the file contains the specific OrderID
            //This Simulates executing a SQL: SELECT*FROM orders WHERE OrderID = '...'
            return lines.anyMatch(line -> line.contains(searchString));
        }catch (IOException e){
            System.err.println("Error simulating DB selection: " + e.getMessage());
            return false;
        }
    }

}
