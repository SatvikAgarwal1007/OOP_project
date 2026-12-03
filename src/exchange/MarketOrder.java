package exchange;

public class MarketOrder extends Order {
    public MarketOrder(String traderId, String side, int quantity) throws InvalidOrderException {
        super(traderId, side, quantity);
    }

    @Override
    public String getType() { return "MARKET"; }

    @Override
    public boolean canMatch(double restingPrice) { return true; }

    @Override
    public boolean restsInBook() { return false; }

    @Override
    public String toString() {
        return "#" + getId() + " " + getSide() + " " + getRemaining() + " (MARKET) (" + getTraderId() + ")";
    }
}
