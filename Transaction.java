import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Transaction record class.
 */
public class Transaction {
    private String productId;
    private String type; // ADD or REMOVE
    private int qtyChange;
    private String time;

    public Transaction(String productId, String type, int qtyChange) {
        this.productId = productId;
        this.type = type;
        this.qtyChange = qtyChange;
        this.time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    // Getters
    public String getProductId() { return productId; }
    public String getType() { return type; }
    public int getQtyChange() { return qtyChange; }
    public String getTime() { return time; }

    @Override
    public String toString() {
        return String.format("Transaction{productId='%s', type='%s', qtyChange=%d, time=%s}", productId, type, qtyChange, time);
    }
}
