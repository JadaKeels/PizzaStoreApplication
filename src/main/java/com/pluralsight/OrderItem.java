package com.pluralsight;

import java.math.BigDecimal;

public abstract class OrderItem {

    public abstract BigDecimal getPrice();

    public abstract String getDescription();
}