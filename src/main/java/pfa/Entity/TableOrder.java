package pfa.Entity;

import jakarta.validation.constraints.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.Date;
import java.util.List;

@Document(collection = "tableOrders")
public class TableOrder {
    @Id
    private String id;

    @NotNull(message = "tableNumber is required")
    @Min(value = 1, message = "tableNumber must be positive")
    private int tableNumber;

    @NotNull(message = "status is required")
    @NotEmpty(message = "status cannot be empty")
    private String status;

    @NotNull(message = "items are required")
    @Size(min = 1, message = "items list cannot be empty")
    private List<Item> items;

    private String specialInstructions;

    @NotNull(message = "preparationTime is required")
    @NotEmpty(message = "preparationTime cannot be empty")
    private String preparationTime;

    @NotNull(message = "articlesCount is required")
    @Min(value = 1, message = "articlesCount must be positive")
    private int articlesCount;

    private Date timestamp;

    public TableOrder() {}
    public TableOrder(int tableNumber, String status, List<Item> items, String specialInstructions, String preparationTime, int articlesCount, Date timestamp) {
        this.tableNumber = tableNumber;
        this.status = status;
        this.items = items;
        this.specialInstructions = specialInstructions;
        this.preparationTime = preparationTime;
        this.articlesCount = articlesCount;
        this.timestamp = timestamp;
    }

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getTableNumber() { return tableNumber; }
    public void setTableNumber(int tableNumber) { this.tableNumber = tableNumber; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }
    public String getSpecialInstructions() { return specialInstructions; }
    public void setSpecialInstructions(String specialInstructions) { this.specialInstructions = specialInstructions; }
    public String getPreparationTime() { return preparationTime; }
    public void setPreparationTime(String preparationTime) { this.preparationTime = preparationTime; }
    public int getArticlesCount() { return articlesCount; }
    public void setArticlesCount(int articlesCount) { this.articlesCount = articlesCount; }
    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }
}