package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    public ReceiptWriter() {
    }

    public void saveReceipt(Order order) {
        try {
            // Create receipts folder if it doesn't exist
            File directory = new File("receipts");
            if (!directory.exists()) {
                directory.mkdir();
            }

            // Generate file name
            String fileName = createFileName(LocalDateTime.now());
            // Full file path
            String filePath = "receipts/" + fileName;
            // Write receipt
            BufferedWriter writer =
                    new BufferedWriter(new FileWriter(filePath));
            writer.write(order.getReceiptDetails());
            writer.close();
            System.out.println("Receipt saved to: " + filePath);
        } catch (IOException e) {
            System.out.println("Error saving receipt.");
            e.printStackTrace();
        }
    }

    public String createFileName(LocalDateTime dateTime) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        return formatter.format(dateTime) + ".txt";
    }
}