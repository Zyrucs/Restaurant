package com.mycompany.restaurante;

public class Burger {
    
    // Private and 'final' attributes to guarantee immutability
    private final String bunType;
    private final String meatType;
    private final boolean hasCheese;
    private final String extras;

    // Private constructor that takes the Builder
    private Burger(BurgerBuilder builder) {
        this.bunType = builder.bunType;
        this.meatType = builder.meatType;
        this.hasCheese = builder.hasCheese;
        this.extras = builder.extras;
    }

    // Getters only, no setters to maintain immutability
    public String getBunType() { return bunType; }
    public String getMeatType() { return meatType; }
    public boolean hasCheese() { return hasCheese; }
    public String getExtras() { return extras; }

    @Override
    public String toString() {
        return "Burger [" +
                "Bun='" + bunType + '\'' +
                ", Meat='" + meatType + '\'' +
                ", Cheese=" + (hasCheese ? "Yes" : "No") +
                ", Extras='" + extras + '\'' +
                ']';
    }

    // --- BUILDER CLASS (STATIC INNER CLASS) ---
    public static class BurgerBuilder {
        // Mandatory attributes
        private final String bunType;
        private final String meatType;
        
        // Optional attributes (initialized with default values)
        private boolean hasCheese = false;
        private String extras = "None";

        // Builder constructor with mandatory attributes
        public BurgerBuilder(String bunType, String meatType) {
            this.bunType = bunType;
            this.meatType = meatType;
        }

        // Configuration methods for optional attributes (Fluent Interface)
        public BurgerBuilder addCheese(boolean hasCheese) {
            this.hasCheese = hasCheese;
            return this;
        }

        public BurgerBuilder addExtras(String extras) {
            this.extras = extras;
            return this;
        }

        // Build method to construct and return the final instance
        public Burger build() {
            return new Burger(this);
        }
    }
}