import java.util.Comparator;

/**
 * Comparator for sorting products by value (price * quantity) ascending.
 */
public class ValueComparator implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2) {
        double v1 = p1.getPrice() * p1.getQuantity();
        double v2 = p2.getPrice() * p2.getQuantity();
        return Double.compare(v1, v2);
    }
}
