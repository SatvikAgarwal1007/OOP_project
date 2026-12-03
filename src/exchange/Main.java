package exchange;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        MatchingEngine engine = new MatchingEngine();

        try {
            engine.submit(new LimitOrder("alice", "BUY", 10, 100.0));
            engine.submit(new LimitOrder("dan", "BUY", 5, 99.0));
            engine.submit(new LimitOrder("carol", "SELL", 8, 101.0));
            System.out.println("Starting book:");
            engine.getBook().print();

            System.out.println("\nBob sends SELL 12 @ 100");
            ArrayList<Trade> trades = engine.submit(new LimitOrder("bob", "SELL", 12, 100.0));
            for (int i = 0; i < trades.size(); i++) {
                System.out.println("TRADE " + trades.get(i));
            }
            engine.getBook().print();

            System.out.println("\nEve sends MARKET BUY 5");
            trades = engine.submit(new MarketOrder("eve", "BUY", 5));
            for (int i = 0; i < trades.size(); i++) {
                System.out.println("TRADE " + trades.get(i));
            }
            engine.getBook().print();

            System.out.println("\nTrying a bad order...");
            engine.submit(new LimitOrder("zed", "BUY", -3, 100.0));
        } catch (InvalidOrderException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}