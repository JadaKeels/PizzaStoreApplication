package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<OrderItem> items;
    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public void removeAll() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : items) {
            total = total.add(item.getPrice());
        }

        return total;
    }

    public String getReceiptDetails() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("=================================\n");
        receipt.append("         PIZZAPLANET\n");
        receipt.append("=================================\n\n");

        for (OrderItem item : items) {
            receipt.append(item.getDescription())
                    .append("\n");
            receipt.append("Price: $")
                    .append(item.getPrice())
                    .append("\n");
            receipt.append("---------------------------------\n");
        }

        receipt.append("\nTOTAL: $")
                .append(getTotal())
                .append("\n");
        receipt.append("=================================\n");
        return receipt.toString();
    }
}