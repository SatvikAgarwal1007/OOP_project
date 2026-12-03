package exchange;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class ExchangeGUI extends JFrame implements ActionListener {
    private MatchingEngine engine = new MatchingEngine();

    private JTextField traderField = new JTextField("alice", 8);
    private JComboBox<String> sideBox = new JComboBox<String>(new String[] {"BUY", "SELL"});
    private JComboBox<String> typeBox = new JComboBox<String>(new String[] {"LIMIT", "MARKET"});
    private JTextField qtyField = new JTextField("10", 5);
    private JTextField priceField = new JTextField("100", 6);
    private JButton submitButton = new JButton("Submit Order");

    private JLabel[] askLabels = new JLabel[5];
    private JLabel[] bidLabels = new JLabel[5];
    private JLabel[] tradeLabels = new JLabel[10];
    private JLabel statusLabel = new JLabel("Enter an order and press Submit");

    public ExchangeGUI() {
        setTitle("Java Street - Simulated Stock Exchange");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new FlowLayout());
        form.add(new JLabel("Trader:"));
        form.add(traderField);
        form.add(new JLabel("Side:"));
        form.add(sideBox);
        form.add(new JLabel("Type:"));
        form.add(typeBox);
        form.add(new JLabel("Qty:"));
        form.add(qtyField);
        form.add(new JLabel("Price:"));
        form.add(priceField);
        form.add(submitButton);
        add(form, BorderLayout.NORTH);

        JPanel bookPanel = new JPanel(new GridLayout(12, 1));
        bookPanel.add(new JLabel("  ASKS (sellers)"));
        for (int i = 0; i < 5; i++) {
            askLabels[i] = new JLabel("");
            askLabels[i].setForeground(Color.RED);
            bookPanel.add(askLabels[i]);
        }
        bookPanel.add(new JLabel("  BIDS (buyers)"));
        for (int i = 0; i < 5; i++) {
            bidLabels[i] = new JLabel("");
            bidLabels[i].setForeground(new Color(0, 130, 0));
            bookPanel.add(bidLabels[i]);
        }

        JPanel tradePanel = new JPanel(new GridLayout(11, 1));
        tradePanel.add(new JLabel("RECENT TRADES"));
        for (int i = 0; i < 10; i++) {
            tradeLabels[i] = new JLabel("");
            tradePanel.add(tradeLabels[i]);
        }
        JPanel middle = new JPanel(new GridLayout(1, 2));
        middle.add(bookPanel);
        middle.add(tradePanel);
        add(middle, BorderLayout.CENTER);

        add(statusLabel, BorderLayout.SOUTH);

        submitButton.addActionListener(this);
        typeBox.addActionListener(this);

        refresh();
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == typeBox) {
            priceField.setEnabled(typeBox.getSelectedItem().equals("LIMIT"));
            return;
        }

        try {
            String trader = traderField.getText();
            String side = (String) sideBox.getSelectedItem();
            int qty = Integer.parseInt(qtyField.getText().trim());

            Order order;
            if (typeBox.getSelectedItem().equals("LIMIT")) {
                double price = Double.parseDouble(priceField.getText().trim());
                order = new LimitOrder(trader, side, qty, price);
            } else {
                order = new MarketOrder(trader, side, qty);
            }

            ArrayList<Trade> trades = engine.submit(order);
            statusLabel.setForeground(Color.BLACK);
            statusLabel.setText("Order " + order.getId() + " accepted, " + trades.size() + " trade(s)");
        } catch (NumberFormatException ex) {
            statusLabel.setForeground(Color.RED);
            statusLabel.setText("Quantity and price must be numbers");
        } catch (InvalidOrderException ex) {
            statusLabel.setForeground(Color.RED);
            statusLabel.setText("Rejected: " + ex.getMessage());
        }
        refresh();
    }

    private void refresh() {
        ArrayList<LimitOrder> asks = engine.getBook().getAsks();
        ArrayList<LimitOrder> bids = engine.getBook().getBids();

        for (int i = 0; i < 5; i++) {
            int index = 4 - i;
            if (index < asks.size()) {
                askLabels[i].setText("  " + asks.get(index));
            } else {
                askLabels[i].setText("");
            }
        }
        for (int i = 0; i < 5; i++) {
            if (i < bids.size()) {
                bidLabels[i].setText("  " + bids.get(i));
            } else {
                bidLabels[i].setText("");
            }
        }

        ArrayList<Trade> log = engine.getTradeLog();
        for (int i = 0; i < 10; i++) {
            int index = log.size() - 1 - i;
            if (index >= 0) {
                tradeLabels[i].setText(log.get(index).toString());
            } else {
                tradeLabels[i].setText("");
            }
        }
    }

    public static void main(String[] args) {
        new ExchangeGUI();
    }
}
