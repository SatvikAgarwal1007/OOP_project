package exchange;

public abstract class Order {
    private static long nextID = 1;

    private final long id;
    private final String traderId;
    private final Side side;
    private final int quantity;
    private int remaining;
    private final long timestamp;

    public order(String traderId, Side side, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        this.id = nextID++;
        this.traderId = traderId;
        this.side = side;
        this.quantity = quantity;
        this.remaining = quantity;
        this.timestamp = System.nanoTime();
    }

    public long getId() {
        return id;
    }
    public String getTraderId() {
        return traderId;
    }
    public Side getSide() {
        return side;
    }
    public int getQuantity() {
        return quantity;
    }
    public int getRemaining() {
        return remaining;
    }
    public long getTimestamp() {
        return timestamp;
    }

    public boolean isFilled() {
        return remaining == 0;
    }

    
}