package com.pluralsight;

import java.math.BigDecimal;

public class GarlicKnots extends OrderItem {

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

    @Override
    public String getDescription() {
        return "Garlic Knots";
    }
}