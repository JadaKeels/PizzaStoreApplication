package com.pluralsight;

import java.math.BigDecimal;

public abstract OrderItem {

    public abstract BigDecimal getPrice ();

    public abstract String getDescription ();
}