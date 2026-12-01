package com.pluralsight;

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

    public BigDecimal getTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for(OrderItem item : items) {
            total = total.add(item.getPrice());
        }

        return total;
    }
