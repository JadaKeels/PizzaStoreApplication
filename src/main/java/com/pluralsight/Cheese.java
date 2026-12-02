package com.pluralsight;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping {

    public Cheese(String name, boolean extraPortion) {
        super(name, extraPortion);
    }

    @Override
    public BigDecimal getPrice(String size) {
        BigDecimal price;

        switch (size.toLowerCase()) {
            case "small":
                price = new BigDecimal("1.00");
                if (extraPortion) {
                    price = price.add(new BigDecimal("0.50"));
                }
                break;

            case "medium":
                price = new BigDecimal("1.50");
                if (extraPortion) {
                    price = price.add(new BigDecimal("1.00"));
                }
                break;

            default:
                price = new BigDecimal("2.00");
                if (extraPortion) {
                    price = price.add(new BigDecimal("1.50"));
                }
        }

        return price;
    }
}