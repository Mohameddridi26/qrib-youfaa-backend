package pfa.config;

import pfa.Entity.TableOrder;
import pfa.Entity.Item;
import pfa.Service.TableOrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final TableOrderService tableOrderService;

    public DataInitializer(TableOrderService tableOrderService) {
        this.tableOrderService = tableOrderService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Vérification des données initiales dans la collection tableOrders...");
        List<TableOrder> existingOrders = tableOrderService.getAllOrders();
        boolean needsInitialization = existingOrders.isEmpty() ||
                existingOrders.stream().noneMatch(order ->
                        order.getTimestamp().after(new Date(System.currentTimeMillis() - 24 * 60 * 60 * 1000))); // Vérifie si aucune commande des dernières 24h

        if (needsInitialization) {
            TableOrder order1 = new TableOrder(12, "NOUVELLE", Arrays.asList(
                    new Item("Burger Royal", "PLAT", 2),
                    new Item("Frites", "PLAT", 2),
                    new Item("Coca Cola", "BOISSON", 2)
            ), "Sans oignons", "15min", 6, new Date());
            TableOrder order2 = new TableOrder(8, "EN_COURS", Arrays.asList(
                    new Item("Salade César", "ENTRÉE", 1),
                    new Item("Saumon grillé", "PLAT", 1),
                    new Item("Vin blanc", "BOISSON", 1)
            ), "Cuisson à point", "20min", 3, new Date());
            TableOrder order3 = new TableOrder(15, "PRETE", Arrays.asList(
                    new Item("Pizza Margherita", "PLAT", 1),
                    new Item("Tiramisu", "DESSERT", 1)
            ), null, "12min", 2, new Date());

            tableOrderService.addOrder(order1);
            tableOrderService.addOrder(order2);
            tableOrderService.addOrder(order3);
            System.out.println("Données initiales insérées avec succès. Nombre de commandes : 3");
        } else {
            System.out.println("Les données initiales récentes existent déjà. Nombre de commandes : " + existingOrders.size());
        }
    }
}