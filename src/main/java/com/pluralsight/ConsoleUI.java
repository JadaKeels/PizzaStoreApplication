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

        System.out.println("\n===== BUILD YOUR PIZZA =====");

        System.out.print("Enter pizza size (Small, Medium, Large): ");
        String size = scanner.nextLine();

        System.out.print("Enter crust type: ");
        String crust = scanner.nextLine();

        System.out.print("Stuffed crust? (yes/no): ");
        boolean stuffedCrust =
                scanner.nextLine().equalsIgnoreCase("yes");

        Pizza pizza = new Pizza(size, crust, stuffedCrust);

        addMeats(pizza);
        addCheeses(pizza);
        addRegularToppings(pizza);
        addSauces(pizza);

        System.out.println("Pizza added to order!");

        return pizza;
    }

    private void addMeats(Pizza pizza) {

        System.out.print("Add meat? (yes/no): ");

        String answer = scanner.nextLine();

        while (answer.equalsIgnoreCase("yes")) {

            System.out.print("Enter meat name: ");
            String meatName = scanner.nextLine();

            System.out.print("Extra portion? (yes/no): ");
            boolean extra =
                    scanner.nextLine().equalsIgnoreCase("yes");

            pizza.addTopping(new Meat(meatName, extra));

            System.out.print("Add another meat? (yes/no): ");
            answer = scanner.nextLine();
        }
    }

    private void addCheeses(Pizza pizza) {

        System.out.print("Add cheese? (yes/no): ");

        String answer = scanner.nextLine();

        while (answer.equalsIgnoreCase("yes")) {

            System.out.print("Enter cheese name: ");
            String cheeseName = scanner.nextLine();

            System.out.print("Extra portion? (yes/no): ");
            boolean extra =
                    scanner.nextLine().equalsIgnoreCase("yes");

            pizza.addTopping(new Cheese(cheeseName, extra));

            System.out.print("Add another cheese? (yes/no): ");
            answer = scanner.nextLine();
        }
    }

    private void addRegularToppings(Pizza pizza) {

        System.out.print("Add regular topping? (yes/no): ");

        String answer = scanner.nextLine();

        while (answer.equalsIgnoreCase("yes")) {

            System.out.print("Enter topping name: ");
            String toppingName = scanner.nextLine();

            pizza.addTopping(
                    new RegularTopping(toppingName));

            System.out.print("Add another regular topping? (yes/no): ");
            answer = scanner.nextLine();
        }
    }

    private void addSauces(Pizza pizza) {

        System.out.print("Add sauce? (yes/no): ");

        String answer = scanner.nextLine();

        while (answer.equalsIgnoreCase("yes")) {

            System.out.print("Enter sauce name: ");
            String sauceName = scanner.nextLine();

            pizza.addTopping(
                    new Sauce(sauceName));

            System.out.print("Add another sauce? (yes/no): ");
            answer = scanner.nextLine();
        }
    }

    public void addDrink() {

        System.out.println("\n===== ADD DRINK =====");

        System.out.print("Enter drink size (Small, Medium, Large): ");
        String size = scanner.nextLine();

        System.out.print("Enter drink flavor: ");
        String flavor = scanner.nextLine();

        Drink drink = new Drink(size, flavor);

        order.addItem(drink);

        System.out.println("Drink added to order!");
    }

    public void addGarlicKnots() {

        GarlicKnots garlicKnots = new GarlicKnots();

        order.addItem(garlicKnots);

        System.out.println("Garlic Knots added to order!");
    }

    public void checkout(Order order) {

        if (order.isEmpty()) {

            System.out.println("Cannot checkout. Order is empty.");
            return;
        }

        System.out.println("\n===== CHECKOUT =====");

        System.out.println(order.getReceiptDetails());

        System.out.println("Order Total: $" + order.getTotal());

        System.out.print("\nConfirm order? (yes/no): ");

        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {

            ReceiptWriter writer = new ReceiptWriter();

            writer.saveReceipt(order);

            System.out.println("Order completed successfully!");

        } else {

            System.out.println("Checkout unsuccessful. Order cancelled.");
        }
    }

    public void cancelOrder() {

        order = new Order();

        System.out.println("Order cancelled.");
    }
}