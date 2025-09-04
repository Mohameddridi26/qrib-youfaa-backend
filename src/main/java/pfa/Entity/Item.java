package pfa.Entity;

import jakarta.validation.constraints.*;

public class Item {
    @NotNull(message = "name is required")
    @NotEmpty(message = "name cannot be empty")
    private String name;

    @NotNull(message = "type is required")
    @NotEmpty(message = "type cannot be empty")
    private String type;

    @NotNull(message = "quantity is required")
    @Min(value = 1, message = "quantity must be positive")
    private int quantity;

    public Item() {}

    public Item(String name, String type, int quantity) {
        this.name = name;
        this.type = type;
        this.quantity = quantity;
    }

    // Getters et Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}