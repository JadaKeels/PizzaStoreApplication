package com.pluralsight;

import java.util.Scanner;

public class ConsoleUI {
    private Scanner scanner;
    private Order order;
    public ConsoleUI(Order order) {
        this.order = order;
        scanner = new Scanner(System.in);
    }

    public void showHomeScreen() {
        boolean running = true;
        while (running) {
            System.out.println("\n===== PIZZAPLANET =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    order = new Order();
                    showOrderScreen(order);
                    break;
                case "0":
                    System.out.println("Thank you for visiting PIZZAPLANET!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        }
    }
    public void showOrderScreen(Order order) {
        System.out.println("\n===== ORDER MENU =====");
        System.out.println("Order Screen Coming Soon");
    }
}
    public void showOrderScreen(Order order) {
        boolean ordering = true;
        while (ordering) {
            System.out.println("\n===== ORDER MENU =====");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    Pizza pizza = buildPizza();
                    order.addItem(pizza);
                    break;
                case "2":
                    addDrink();
                    break;
                case "3":
                    addGarlicKnots();
                    break;
                case "4":
                    checkout(order);
                    ordering = false;
                    break;
                case "0":
                    cancelOrder();
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid selection.");
            }
        }
    }

    public Pizza buildPizza() {
        System.out.print("Enter size (Small, Medium, Large): ");
        String size = scanner.nextLine();
        System.out.print("Enter crust type: ");
        String crust = scanner.nextLine();
        System.out.print("Stuffed crust? (yes/no): ");
        boolean stuffedCrust =
                scanner.nextLine().equalsIgnoreCase("yes");
        Pizza pizza = new Pizza(size, crust, stuffedCrust);
        System.out.print("Add meat? (yes/no): ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            System.out.print("Meat name: ");
            String meatName = scanner.nextLine();
            System.out.print("Extra portion? (yes/no): ");
            boolean extra =
                    scanner.nextLine().equalsIgnoreCase("yes");
            pizza.addTopping(
                    new Meat(meatName, extra));
        }

        System.out.print("Add cheese? (yes/no): ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            System.out.print("Cheese name: ");
            String cheeseName = scanner.nextLine();
            System.out.print("Extra portion? (yes/no): ");
            boolean extra =
                    scanner.nextLine().equalsIgnoreCase("yes");
            pizza.addTopping(
                    new Cheese(cheeseName, extra));
        }

        System.out.print("Add regular topping? (yes/no): ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            System.out.print("Topping name: ");
            String toppingName = scanner.nextLine();
            pizza.addTopping(
                    new RegularTopping(toppingName));
        }

        System.out.print("Add sauce? (yes/no): ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            System.out.print("Sauce name: ");
            String sauceName = scanner.nextLine();
            pizza.addTopping(
                    new Sauce(sauceName));
        }

        System.out.println("Pizza added!");
        return pizza;
    }

    public void addDrink() {
        System.out.print("Drink size: ");
        String size = scanner.nextLine();
        System.out.print("Drink flavor: ");
        String flavor = scanner.nextLine();
        Drink drink = new Drink(size, flavor);
        order.addItem(drink);
        System.out.println("Drink added!");
    }

    public void addGarlicKnots() {
        GarlicKnots knots = new GarlicKnots();
        order.addItem(knots);
        System.out.println("Garlic knots added!");
    }

    public void checkout(Order order) {
        if (order.isEmpty()) {
            System.out.println("Order is empty.");
            return;
        }

        System.out.println("\n===== CHECKOUT =====");
        System.out.println(
                order.getReceiptDetails());
        System.out.print(
                "Confirm order? (yes/no): ");
        String confirmation =
                scanner.nextLine();
        if (confirmation.equalsIgnoreCase("yes")) {
            ReceiptWriter writer =
                    new ReceiptWriter();
            writer.saveReceipt(order);
            System.out.println(
                    "Order completed.");
        }

        else {
            System.out.println(
                    "Checkout cancelled.");
        }
    }

    public void cancelOrder() {
        order.removeAll();
        System.out.println(
                "Order cancelled.");
    }

    public String getValidMenuChoice() {
        return scanner.nextLine().trim();
    }
}

