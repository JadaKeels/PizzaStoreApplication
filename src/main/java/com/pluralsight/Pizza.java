package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza extends OrderItem {

    private String crust;
    private String size;
    private boolean stuffedCrust;
    private List<Topping> toppings;

    public Pizza(String size, String crust, boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {

        BigDecimal total;

        switch (size.toLowerCase()) {
            case "small":
                total = new BigDecimal("8.00");
                break;

            case "medium":
                total = new BigDecimal("10.00");
                break;

            default:
                total = new BigDecimal("12.00");
                break;
        }

        if (stuffedCrust) {
            total = total.add(new BigDecimal("2.00"));
        }

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }

        return total;
    }

    @Override
    public String getDescription() {

        StringBuilder description = new StringBuilder();

        description.append(size)
                .append(" Pizza\n");

        description.append("Crust: ")
                .append(crust)
                .append("\n");

        if (stuffedCrust) {
            description.append("Stuffed Crust\n");
        }

        description.append("Toppings:\n");

        for (Topping topping : toppings) {
            description.append("- ")
                    .append(topping.getDescription())
                    .append("\n");
        }

        return description.toString();
    }

    public String getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public List<Topping> getToppings() {
        return toppings;
    }
}