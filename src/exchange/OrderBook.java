package exchange;

import java.util.*;

public class OrderBook {
    private ArrayList<LimitOrder> bids = new ArrayList<LimitOrder>();
    private ArrayList<LimitOrder> asks = new ArrayList<LimitOrder>();

    public void add(LimitOrder order) {
        if (order.isBuy()) {
            bids.add(order);
            Collections.sort(bids, new BidComparator());
        } else {
            asks.add(order);
            Collections.sort(asks, new AskComparator());
        }
    }

    public ArrayList<LimitOrder> getOppositeSide(Order order) {
        if (order.isBuy()) {
            return asks;
        } else {
            return bids;
        }
    }

    public ArrayList<LimitOrder> getBids() { return bids; }
    public ArrayList<LimitOrder> getAsks() { return asks; }

    public void print() {
        System.out.println("---- ASKS (sellers) ----");
        for (int i = asks.size() - 1; i >= 0; i--) {
            System.out.println("  " + asks.get(i));
        }
        System.out.println("---- BIDS (buyers) -----");
        for (int i = 0; i < bids.size(); i++) {
            System.out.println("  " + bids.get(i));
        }
        System.out.println("------------------------");
    }
}