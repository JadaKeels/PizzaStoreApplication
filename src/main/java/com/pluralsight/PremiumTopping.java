package com.pluralsight;

public abstract class PremiumTopping extends Topping {

    protected boolean extraPortion;
    public PremiumTopping(String name, boolean extraPortion) {

        super(name);
        this.extraPortion = extraPortion;
    }
}