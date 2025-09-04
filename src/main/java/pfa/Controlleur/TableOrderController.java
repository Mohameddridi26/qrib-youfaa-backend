package pfa.Controlleur;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import pfa.Entity.TableOrder;
import pfa.Service.TableOrderService;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@Validated
public class TableOrderController {

    private final TableOrderService service;

    @Autowired
    public TableOrderController(TableOrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<Map<String, Object>> getAllOrders() {
        List<TableOrder> orders = service.getAllOrders();
        System.out.println("Nombre d'ordres récupérés : " + orders.size());
        return orders.stream().map(order -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", order.getId());
            map.put("tableNumber", order.getTableNumber());
            map.put("status", order.getStatus());
            map.put("items", order.getItems());
            map.put("specialNotes", order.getSpecialInstructions() != null ? List.of(order.getSpecialInstructions()) : Collections.emptyList());
            map.put("estimatedTime", parseMinutes(order.getPreparationTime()));
            map.put("timeElapsed", calcElapsedMinutes(order.getTimestamp()));
            map.put("articlesCount", order.getArticlesCount());
            map.put("createdAt", order.getTimestamp());
            map.put("updatedAt", order.getTimestamp());
            return map;
        }).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getOrderById(@PathVariable String id) {
        return service.getOrderById(id)
                .map(order -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", order.getId());
                    map.put("tableNumber", order.getTableNumber());
                    map.put("status", order.getStatus());
                    map.put("items", order.getItems());
                    map.put("specialNotes", order.getSpecialInstructions() != null ? List.of(order.getSpecialInstructions()) : Collections.emptyList());
                    map.put("estimatedTime", parseMinutes(order.getPreparationTime()));
                    map.put("timeElapsed", calcElapsedMinutes(order.getTimestamp()));
                    map.put("articlesCount", order.getArticlesCount());
                    map.put("createdAt", order.getTimestamp());
                    map.put("updatedAt", order.getTimestamp());
                    return map;
                })
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> addOrder(@Valid @RequestBody TableOrder order) {
        System.out.println("Corps reçu avant validation : " + (order != null ? order.toString() : "null"));
        try {
            TableOrder savedOrder = service.addOrder(order);
            return ResponseEntity.ok(savedOrder);
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
            return ResponseEntity.badRequest().body("Erreur interne : " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<TableOrder> updateOrder(@PathVariable String id, @Valid @RequestBody TableOrder order) {
        TableOrder updatedOrder = service.updateOrder(id, order);
        return updatedOrder != null ? ResponseEntity.ok(updatedOrder) : ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TableOrder> updateOrderStatus(@PathVariable String id, @RequestBody Map<String, String> payload) {
        System.out.println("Requête PATCH reçue pour l'ID " + id + " avec payload : " + payload);
        TableOrder order = service.getOrderById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        String newStatus = payload.get("status");
        if (newStatus == null || newStatus.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }
        order.setStatus(newStatus); // Mettre à jour le statut
        TableOrder updatedOrder = service.updateOrder(id, order); // Sauvegarder dans MongoDB
        return ResponseEntity.ok(updatedOrder);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable String id) {
        service.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        System.out.println("Validation failed: " + errorMessage);
        return ResponseEntity.badRequest().body("Validation failed: " + errorMessage);
    }

    private int parseMinutes(String preparationTime) {
        if (preparationTime == null) return 0;
        return Integer.parseInt(preparationTime.replaceAll("\\D", ""));
    }

    private int calcElapsedMinutes(Date timestamp) {
        if (timestamp == null) return 0;
        long diff = (new Date().getTime() - timestamp.getTime()) / (60 * 1000);
        return (int) diff;
    }
}