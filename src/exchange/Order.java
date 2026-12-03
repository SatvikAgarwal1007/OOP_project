package exchange;

public abstract class Order {
    private static int nextId = 1;

    private int id;
    private String traderId;
    private String side;
    private int quantity;
    private int remaining;

    public Order(String traderId, String side, int quantity) throws InvalidOrderException {
        if (traderId == null || traderId.trim().length() == 0) {
            throw new InvalidOrderException("Trader name is empty");
        }
        if (!side.equals("BUY") && !side.equals("SELL")) {
            throw new InvalidOrderException("Side must be BUY or SELL");
        }
        if (quantity <= 0) {
            throw new InvalidOrderException("Quantity must be positive");
        }
        this.id = nextId;
        nextId++;
        this.traderId = traderId;
        this.side = side;
        this.quantity = quantity;
        this.remaining = quantity;
    }

    public int getId() { return id; }
    public String getTraderId() { return traderId; }
    public String getSide() { return side; }
    public int getQuantity() { return quantity; }
    public int getRemaining() { return remaining; }

    public boolean isBuy() { return side.equals("BUY"); }
    public boolean isFilled() { return remaining == 0; }

    public void fill(int qty) {
        remaining = remaining - qty;
    }

    public abstract String getType();

    public abstract boolean canMatch(double restingPrice);

    public abstract boolean restsInBook();
}