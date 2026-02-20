package com.mycompany.restaurante;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("--- BURGER ORDERING SYSTEM ---\n");

        // 1. Basic burger creation (Only mandatory attributes)
        Burger basicBurger = new Burger.BurgerBuilder("White Bun", "Beef Patty")
                // Optional methods are not called
                .build();

        // 2. Special burger creation (Mandatory + chained optional attributes)
        Burger specialBurger = new Burger.BurgerBuilder("Brioche Bun", "Double Angus Beef")
                .addCheese(true)
                .addExtras("Lettuce, Tomato, Bacon, BBQ Sauce")
                .build();

        // 3. Vegetarian option creation
        Burger veggieBurger = new Burger.BurgerBuilder("Whole Wheat Bun", "Lentil Patty")
                .addExtras("Caramelized onions, Mushrooms")
                .build(); // Cheese is explicitly omitted

        // Show results in console
        System.out.println("Order 1: " + basicBurger.toString());
        System.out.println("Order 2: " + specialBurger.toString());
        System.out.println("Order 3: " + veggieBurger.toString());
    }
}