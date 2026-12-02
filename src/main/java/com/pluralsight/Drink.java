package com.pluralsight;

public class Drink {

    private String size;
    private String flavor;

    public Drink(String size, String flavor);

    @Override
    public BigDecimal getPrice() {

        switch (size.toLowerCase()) {

            case "small":
                return new BigDecimal("2.00");

            case "medium":
                return new BigDecimal("2.50");

            default:
                return new BigDecimal("3.00");
        }
    }
}