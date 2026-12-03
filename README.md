#PIZZAPLANET

- PIZZAPLANET is a console-based ordering application designed for pizza shop customers.

## Description of the Project

- PIZZAPLANET is a console-based pizza ordering application designed for customers of a pizza restaurant. Users can
build custom pizzas, add drinks and garlic knots, review their orders, and generate a receipt at checkout. The
application helps streamline the ordering process by accurately calculating prices based on pizza size, crust
type, and selected toppings. It solves the problem of manually tracking customer orders by providing an organized and
efficient ordering system. The system is intended for pizza shop customers and employees who need a reliable way to
create, manage, and finalize orders.


## Class Diagram

![Class Diagram] <img width="1662" height="1347" alt="Pizzapalace drawio" src="https://github.com/user-attachments/assets/440b035d-4932-4cbe-9408-3d8a5d942def" />



## Features

- Home Screen
- Order Menu
- Pizza Builder
- Drink Ordering
- Garlic Knots
- Checkout
- Receipt Generation

## User Stories

- As a customer, I want to start a new order so that I can purchase food
- As a customer, I want to exit the application so that I can close the program
- As a customer, I want to view my current order so that I can track my items
- As a customer, I want to add a pizza so that I can customize my meal
- As a customer, I want to add a drink so that I can purchase a beverage
- As a customer, I want to add garlic knots so that I can purchase a side item
- As a customer, I want to customize my pizza toppings so that I can create my preferred pizza
- As a customer, I want to review my order so that I can verify its accuracy
- As a customer, I want to see the total price so that I know the cost
- As a customer, I want to confirm my order so that a receipt is generated
- As a customer, I want to cancel my order so that it is deleted and I can start over


## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/YourMainClassName.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'YourMainClassName.main()'.

### Data and configuration

## Technologies Used

- Java 17
- IntelliJ IDEA

## Demo


![Main menu] <img width="1731" height="472" alt="Screenshot 2026-12-03 141421" src="https://github.com/user-attachments/assets/e7ed7d50-3461-4a7b-93f6-0834e19b2339" />


![Order Complete] <img width="1053" height="613" alt="Screenshot 2026-12-03 141647" src="https://github.com/user-attachments/assets/5ad256dd-13c3-4df5-981f-e7692c602f90" />




## A piece of code I am proud of


```java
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
   if (stuffedCrust) {
       total = total.add(new BigDecimal("2.00"));
   }
   for (Topping topping : toppings) {
       total = total.add(topping.getPrice(size));
   }
   return total;
}
```
This is the code I am most proud of because it brings together several object-oriented programming concepts to solve
a real business problem. The method dynamically calculates the cost of a pizza based on its size, stuffed crust option,
and selected toppings, ensuring accurate pricing for every order. It also demonstrates polymorphism by calling the
appropriate getPrice() method for each topping type without needing to know whether the topping is a meat, cheese,
sauce, or regular topping. This solution helped me better understand inheritance, abstraction, collections, and how
 multiple classes work together to create a flexible and maintainable application.



## Future Work

- Customer royalty rewards
- Delivery tracking

## Resources

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- https://yearup.brightspace.com/d2l/le/enhancedSequenceViewer/12949?url=https%3A%2F%2Fa8aef0e2-4090-467b-bc7e-c872d64ba733.sequences.api.brightspace.com%2F12949%2Factivity%2F662667%3FfilterOnDatesAndDepth%3D1

## Author

- **Jada Keels**
Software Student

## Thanks

- Thank you to Raymond for your continuous knowledge, help and feedback. Thank you to my peers for feedback as well.
