import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SummaryReceiptPanel extends JPanel {
    private DefaultTableModel model;
    private JTextField nameField, promoField;
    private JCheckBox confirmBox;
    private JLabel totalLabel;
    private double discountRate = 0.0;
    private double grandTotal = 0.0;

    private final OrderManager order;

    public SummaryReceiptPanel(DrinkKioskApp app, OrderManager order) {
        this.order = order;
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JLabel title = new JLabel("Order Summary & Checkout", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        String[] cols = { "Item", "Quantity", "Price (RM)", "Subtotal (RM)" };
        model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel south = new JPanel();
        south.setLayout(new BoxLayout(south, BoxLayout.Y_AXIS));

        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputRow.add(new JLabel("Customer Name: "));
        nameField = new JTextField(13);
        inputRow.add(nameField);

        inputRow.add(new JLabel("Promo (TEA10): "));
        promoField = new JTextField(8);
        JButton applyBtn = new JButton("Apply");
        applyBtn.addActionListener(e -> applyPromo());

        // Keyboard Event: tekan Enter pada promoField
        promoField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    applyPromo();
                }
            }
        });

        inputRow.add(promoField);
        inputRow.add(applyBtn);
        south.add(inputRow);

        confirmBox = new JCheckBox("I confirm my drink order and total payment.");
        south.add(confirmBox);

        totalLabel = new JLabel("Total: RM 0.00");
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        south.add(totalLabel);

        JButton backBtn = new JButton("<< Back");
        JButton payBtn = new JButton("Confirm & Pay");
        JButton newBtn = new JButton("New Order");

        backBtn.addActionListener(e -> app.showPage("ORDER"));
        newBtn.addActionListener(e -> app.resetAll());

        payBtn.addActionListener(e -> {
            String cust = nameField.getText().trim();
            if (cust.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter customer name.");
                return;
            }
            if (!confirmBox.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please tick the confirmation box.");
                return;
            }

            order.saveOrder(cust, grandTotal);
            String receipt = "=== DRINK RECEIPT ===\n"
                    + "Customer: " + cust + "\n"
                    + "Drink: " + order.drinkName + " (" + order.cupSize + ")\n"
                    + "Quantity: " + order.quantity + " | Sugar: " + order.sugarLevel + "%\n"
                    + totalLabel.getText();
            order.saveReceiptTxt(receipt);
            JOptionPane.showMessageDialog(this, receipt, "Order Complete", JOptionPane.INFORMATION_MESSAGE);
        });

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnRow.add(backBtn);
        btnRow.add(payBtn);
        btnRow.add(newBtn);
        south.add(btnRow);

        add(south, BorderLayout.SOUTH);
    }

    public void applyPromo() {
        if (promoField.getText().trim().equalsIgnoreCase("TEA10")) {
            discountRate = 0.10;
            JOptionPane.showMessageDialog(this, "10% discount applied!");
        } else {
            discountRate = 0.0;
            JOptionPane.showMessageDialog(this, "No valid promo applied.");
        }
        refreshTable();
    }

    public void refreshTable() {
        model.setRowCount(0);
        double unitDrink = order.drinkPrice + order.sizeExtra;
        double drinkSub = unitDrink * order.quantity;

        model.addRow(new Object[] {
                order.drinkName + " (" + order.cupSize + ", " + order.sugarLevel + "% sugar)",
                order.quantity,
                String.format("%.2f", unitDrink),
                String.format("%.2f", drinkSub)
        });

        double sum = drinkSub;
        for (int i = 0; i < order.toppings.size(); i++) {
            double topPrice = order.toppingPrices.get(i) * order.quantity;
            model.addRow(new Object[] {
                    order.toppings.get(i) + " (x" + order.quantity + ")",
                    order.quantity,
                    String.format("%.2f", order.toppingPrices.get(i)),
                    String.format("%.2f", topPrice)
            });
            sum += topPrice;
        }

        double afterDisc = sum - (sum * discountRate);
        double tax = afterDisc * 0.06;
        grandTotal = afterDisc + tax;

        totalLabel.setText(String.format("After Disc: RM %.2f | Tax (6%%): RM %.2f | Grand Total: RM %.2f",
                afterDisc, tax, grandTotal));
    }

    public void resetPanel() {
        discountRate = 0.0;
        grandTotal = 0.0;
        nameField.setText("");
        promoField.setText("");
        confirmBox.setSelected(false);
        model.setRowCount(0);
        totalLabel.setText("Total: RM 0.00");
    }
}