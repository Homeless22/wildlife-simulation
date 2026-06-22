package main.java.enums;

public enum Property {
    PROPERTY_WEIGHT("weight"),
    PROPERTY_MAX_CAPACITY("max-capacity"),
    PROPERTY_SPEED("speed"),
    PROPERTY_FOOD_NEEDED("food-needed"),
    PROPERTY_INITIAL_COUNT("initial-count"),
    PROPERTY_WEIGHT_LOSS("weight-loss");

    private final String value;

    Property(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
