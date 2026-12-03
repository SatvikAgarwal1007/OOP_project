package exchange;

public class Trade {
    private String buyer;
    private String seller;
    private double price;
    private int quantity;

    public Trade(String buyer, String seller, double price, int quantity) {
        this.buyer = buyer;
        this.seller = seller;
        this.price = price;
        this.quantity = quantity;
    }

    public String getBuyer() { return buyer; }
    public String getSeller() { return seller; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return quantity + " @ " + price + "   " + buyer + " bought from " + seller;
    }
}