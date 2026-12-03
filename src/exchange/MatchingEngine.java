package exchange;

import java.util.*;

public class MatchingEngine {
    private OrderBook book = new OrderBook();
    private ArrayList<Trade> tradeLog = new ArrayList<Trade>();

    public synchronized ArrayList<Trade> submit(Order incoming) {
        ArrayList<Trade> trades = new ArrayList<Trade>();
        ArrayList<LimitOrder> opposite = book.getOppositeSide(incoming);

        while (!incoming.isFilled() && opposite.size() > 0) {
            LimitOrder resting = opposite.get(0);
            if (!incoming.canMatch(resting.getPrice())) {
                break;
            }

            int qty = Math.min(incoming.getRemaining(), resting.getRemaining());
            incoming.fill(qty);
            resting.fill(qty);

            Trade t;
            if (incoming.isBuy()) {
                t = new Trade(incoming.getTraderId(), resting.getTraderId(), resting.getPrice(), qty);
            } else {
                t = new Trade(resting.getTraderId(), incoming.getTraderId(), resting.getPrice(), qty);
            }
            trades.add(t);
            tradeLog.add(t);

            if (resting.isFilled()) {
                opposite.remove(0);
            }
        }

        if (!incoming.isFilled() && incoming.restsInBook()) {
            book.add((LimitOrder) incoming);
        }
        return trades;
    }

    public OrderBook getBook() { return book; }
    public ArrayList<Trade> getTradeLog() { return tradeLog; }
}
