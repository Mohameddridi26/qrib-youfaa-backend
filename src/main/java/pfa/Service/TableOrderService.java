package pfa.Service;

import pfa.Entity.TableOrder;
import pfa.Repository.TableOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class TableOrderService {
    private final TableOrderRepository repository;

    @Autowired
    public TableOrderService(TableOrderRepository repository) {
        this.repository = repository;
    }

    public List<TableOrder> getAllOrders() {
        return repository.findAll();
    }

    public Optional<TableOrder> getOrderById(String id) {
        return repository.findById(id);
    }

    public TableOrder addOrder(TableOrder order) {
        if (order.getTimestamp() == null) {
            order.setTimestamp(new Date());
        }
        return repository.save(order);
    }

    public TableOrder updateOrder(String id, TableOrder orderDetails) {
        Optional<TableOrder> optionalOrder = repository.findById(id);
        if (optionalOrder.isPresent()) {
            TableOrder order = optionalOrder.get();
            // Mettre à jour uniquement le statut, laisser les autres champs inchangés
            if (orderDetails.getStatus() != null) {
                order.setStatus(orderDetails.getStatus());
                System.out.println("Updating status for order " + id + " to " + orderDetails.getStatus());
                try {
                    return repository.save(order);
                } catch (Exception e) {
                    System.out.println("Failed to update order " + id + " due to: " + e.getMessage());
                    return null; // Ou lever une exception selon votre besoin
                }
            } else {
                System.out.println("No status provided for order " + id + ", update skipped.");
                return order; // Retourner l'ordre sans modification si pas de statut
            }
        }
        System.out.println("Order not found with id: " + id);
        return null;
    }

    public void deleteOrder(String id) {
        repository.deleteById(id);
    }
}