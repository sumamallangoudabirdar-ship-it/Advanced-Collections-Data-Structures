import java.util.Comparator;

/**
 * Comparator for sorting products by name (case-insensitive).
 */
public class NameComparator implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2) {
        return p1.getName().compareToIgnoreCase(p2.getName());
    }
}
