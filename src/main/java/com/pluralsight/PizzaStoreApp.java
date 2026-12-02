package com.pluralsight;

public class PizzaStoreApp {
    public static void main(String[] args) {

        Order order = new Order();

        ConsoleUI ui = new ConsoleUI(order);

        ui.showHomeScreen();
    }
}