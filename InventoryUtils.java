import java.util.*;

/**
 * Utility methods for inventory operations.
 */
public class InventoryUtils {

    /**
     * Sorts inventory using the given comparator.
     */
    public static void sortInventory(List<Product> inventory, Comparator<Product> comparator) {
        inventory.sort(comparator);
    }

    /**
     * Validates a product: non-empty id/name, positive price/quantity.
     */
    public static boolean isValidProduct(Product product) {
        return product != null &&
               product.getId() != null && !product.getId().trim().isEmpty() &&
               product.getName() != null && !product.getName().trim().isEmpty() &&
               product.getPrice() > 0 &&
               product.getQuantity() >= 0;
    }

    /**
     * Computes total value of inventory (sum of price * quantity).
     */
    public static double computeTotalValue(List<Product> inventory) {
        return inventory.stream()
                .filter(p -> p.getQuantity() > 0)
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();
    }

    /**
     * Finds product by ID.
     */
    public static Product findProductById(List<Product> inventory, String id) {
        return inventory.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Convenience methods for common sorts
    public static void sortByPrice(List<Product> inventory) {
        sortInventory(inventory, new PriceComparator());
    }

    public static void sortByValue(List<Product> inventory) {
        sortInventory(inventory, new ValueComparator());
    }

    public static void sortByName(List<Product> inventory) {
        sortInventory(inventory, new NameComparator());
    }
}
