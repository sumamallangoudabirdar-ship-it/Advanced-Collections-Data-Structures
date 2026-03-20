import java.util.*; 

/**
 * Interactive Inventory Management System.
 */
public class InventoryManagementSystem {
    private List<Product> inventory = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();
    private Stack<Transaction> undoStack = new Stack<>();

    /**
     * Adds a product if valid.
     */
    public boolean addProduct(Product product) {
        if (InventoryUtils.isValidProduct(product)) {
            inventory.add(product);
            Transaction t = new Transaction(product.getId(), "ADD", product.getQuantity());
            transactions.add(t);
            undoStack.push(t);
            return true;
        }
        return false;
    }

    /**
     * Updates quantity for product ID (positive for add, negative for remove).
     */
    public boolean updateQuantity(String productId, int delta) {
        Product product = InventoryUtils.findProductById(inventory, productId);
        if (product != null && product.getQuantity() + delta >= 0) {
            inventory.remove(product);
            Product updated = new Product(productId, product.getName(), product.getPrice(), product.getQuantity() + delta);
            inventory.add(updated);
            Transaction t = new Transaction(productId, delta > 0 ? "ADD" : "REMOVE", Math.abs(delta));
            transactions.add(t);
            undoStack.push(t);
            return true;
        }
        return false;
    }

    public void sortByPrice() {
        InventoryUtils.sortByPrice(inventory);
    }

    public void sortByValue() {
        InventoryUtils.sortByValue(inventory);
    }

    public void sortByName() {
        InventoryUtils.sortByName(inventory);
    }

    public void displayInventory() {
        double totalValue = InventoryUtils.computeTotalValue(inventory);
        System.out.println("\n=== Inventory ===");
        if (inventory.isEmpty()) {
            System.out.println("No products.");
        } else {
            inventory.forEach(System.out::println);
            System.out.printf("Total Value: %.2f%n", totalValue);
        }
    }

    public void displayTransactions() {
        System.out.println("\n=== Recent Transactions ===");
        if (transactions.isEmpty()) {
            System.out.println("No transactions.");
        } else {
            int start = Math.max(0, transactions.size() - 10);
            for (int i = start; i < transactions.size(); i++) {
                System.out.println(transactions.get(i));
            }
        }
    }

    public void searchProducts(String query) {
        System.out.println("\n=== Search Results for '" + query + "' ===");
        boolean found = false;
        for (Product p : inventory) {
            if (p.getId().toLowerCase().contains(query.toLowerCase()) || 
                p.getName().toLowerCase().contains(query.toLowerCase())) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found.");
        }
    }

    public void lowStockAlerts() {
        System.out.println("\n=== Low Stock Alerts (qty < 5) ===");
        boolean found = false;
        for (Product p : inventory) {
            if (p.getQuantity() < 5) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No low stock items.");
        }
    }

    public void inventoryStatistics() {
        if (inventory.isEmpty()) {
            System.out.println("\n=== Statistics ===\nNo products.");
            return;
        }
        double totalValue = InventoryUtils.computeTotalValue(inventory);
        double avgPrice = inventory.stream().mapToDouble(Product::getPrice).average().orElse(0);
        long lowCount = inventory.stream().filter(p -> p.getQuantity() < 5).count();
        System.out.printf("\n=== Inventory Statistics ===%n");
        System.out.printf("Total Products: %d%n", inventory.size());
        System.out.printf("Total Value: %.2f%n", totalValue);
        System.out.printf("Average Price: %.2f%n", avgPrice);
        System.out.printf("Low Stock Items (<5): %d%n", lowCount);
    }

    public void undoLast() {
        if (undoStack.isEmpty()) {
            System.out.println("\nNo actions to undo.");
            return;
        }
        Transaction last = undoStack.pop();
        String id = last.getProductId();
        int delta = last.getQtyChange();
        String type = last.getType();
        if ("ADD".equals(type)) {
            // Undo add: remove product
            Product p = InventoryUtils.findProductById(inventory, id);
            if (p != null) {
                inventory.remove(p);
                System.out.println("\nUndid ADD for " + id);
            }
        } else {
            // Undo remove/add qty: reverse delta
            updateQuantity(id, -delta * (type.equals("REMOVE") ? 1 : -1));
            System.out.println("\nUndid " + type + " for " + id);
        }
        transactions.removeLast(); // simplistic undo
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManagementSystem ims = new InventoryManagementSystem();

        System.out.println("INVENTORY MANAGEMENT SYSTEM ===");
        while (true) {
            System.out.println("1. Add Product");
            System.out.println("2. Update Quantity");
            System.out.println("3. View Products (Sorted)");
            System.out.println("4. Search Products");
            System.out.println("5. Low Stock Alerts");
            System.out.println("6. Transaction History");
            System.out.println("7. Inventory Statistics");
            System.out.println("8. Undo Last Update");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Price: ");
                    double price = scanner.nextDouble();
                    System.out.print("Quantity: ");
                    int qty = scanner.nextInt();
                    scanner.nextLine();
                    if (ims.addProduct(new Product(id, name, price, qty))) {
                        System.out.println("Product added.");
                    } else {
                        System.out.println("Invalid product.");
                    }
                    break;
                case 2:
                    System.out.print("Product ID: ");
                    String pid = scanner.nextLine();
                    System.out.print("Delta (+add, -remove): ");
                    int delta = scanner.nextInt();
                    scanner.nextLine();
                    if (ims.updateQuantity(pid, delta)) {
                        System.out.println("Quantity updated.");
                    } else {
                        System.out.println("Product not found or invalid qty.");
                    }
                    break;
                case 3:
                    System.out.print("Sort by (1:Name, 2:Price, 3:Value): ");
                    int sort = scanner.nextInt();
                    scanner.nextLine();
                    if (sort == 1) ims.sortByName();
                    else if (sort == 2) ims.sortByPrice();
                    else if (sort == 3) ims.sortByValue();
                    else System.out.println("Invalid sort.");
                    ims.displayInventory();
                    break;
                case 4:
                    System.out.print("Search query: ");
                    String query = scanner.nextLine();
                    ims.searchProducts(query);
                    break;
                case 5:
                    ims.lowStockAlerts();
                    break;
                case 6:
                    ims.displayTransactions();
                    break;
                case 7:
                    ims.inventoryStatistics();
                    break;
                case 8:
                    ims.undoLast();
                    break;
                case 9:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
            System.out.println();
        }
    }
}

