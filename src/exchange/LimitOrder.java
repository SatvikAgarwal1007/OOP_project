package exchange;

public class LimitOrder extends Order {
    private double price;

    public LimitOrder(String traderId, String side, int quantity, double price) throws InvalidOrderException {
        super(traderId, side, quantity);
        if (price <= 0) {
            throw new InvalidOrderException("Price must be positive");
        }
        this.price = price;
    }

    public double getPrice() { return price; }

    @Override
    public String getType() { return "LIMIT"; }

    @Override
    public boolean canMatch(double restingPrice) {
        if (isBuy()) {
            return restingPrice <= price;
        } else {
            return restingPrice >= price;
        }
    }

    @Override
    public boolean restsInBook() { return true; }

    @Override
    public String toString() {
        return "#" + getId() + " " + getSide() + " " + getRemaining() + " @ " + price + " (" + getTraderId() + ")";
    }
}