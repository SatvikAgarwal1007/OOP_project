package exchange;

public class LimitOrder extends Order {
    private final double price;

    public LimitOrder(String traderId, Side side, int quantity, double price) {
        super(traderId, side, quantity);
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String getType() {
        return "LIMIT";
    }
    @Override 

    public String toString() {
        return "#" + getId() + " " + getSide() + " " + getRemaining() + "/" + getQuantity() + " @ " + price + " ( " + getTraderId() + " )";
    }
}
