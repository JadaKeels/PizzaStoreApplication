package com.pluralsight;

public class Pizza {

    private String crust;
    private String size;
    private boolean stuffedCrust;
    private List<Topping> toppings;

    public Pizza(String size,
                 String crust,
                 boolean stuffedCrust) {

        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
        toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {

        BigDecimal total;

        switch(size.toLowerCase()) {
            case "small":

                total = new BigDecimal("8.00");
                break;

            case "medium":
                total = new BigDecimal("10.00");
                break;

            default:
                total = new BigDecimal("12.00");
        }

        if(stuffedCrust) {
            total = total.add(new BigDecimal("2.00"));
        }

        for(Topping topping : toppings) {
            total = total.add(topping.getPrice(size));
        }

        return total;
    }

    @Override

    public String getDescription() {

        StringBuilder description = new StringBuilder();
        description.append("Pizza Size: ")
                .append(size)
                .append("\n");

        description.append("Crust: ")
                .append(crust)
                .append("\n");

        description.append("Stuffed Crust: ")
                .append(stuffedCrust ? "Yes" : "No")
                .append("\n");

        description.append("Toppings:\n");

        for (Topping topping : toppings) {
        }

            description.append("- ")
                    .append(topping.getDescription())
                    .append("\n");
        }

        return description.toString();
    }
