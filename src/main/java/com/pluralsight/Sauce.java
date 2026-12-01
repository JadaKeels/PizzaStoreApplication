package com.pluralsight;

public class Sauce extends Topping {

    public Sauce(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(String size) {
        return BigDecimal.ZERO;
    }
}
