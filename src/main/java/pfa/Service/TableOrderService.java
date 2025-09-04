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
        return repository.findAll(); // Corrige pour utiliser le repository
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
            order.setTableNumber(orderDetails.getTableNumber());
            order.setStatus(orderDetails.getStatus());
            order.setItems(orderDetails.getItems());
            order.setSpecialInstructions(orderDetails.getSpecialInstructions());
            order.setPreparationTime(orderDetails.getPreparationTime());
            order.setArticlesCount(orderDetails.getArticlesCount());
            return repository.save(order);
        }
        return null;
    }

    public void deleteOrder(String id) {
        repository.deleteById(id);
    }
}