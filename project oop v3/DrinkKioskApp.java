import javax.swing.*;
import java.awt.*;

public class DrinkKioskApp extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    private OrderManager order = new OrderManager();

    private DrinkOrderPanel orderPanel;
    private SummaryReceiptPanel summaryPanel;

    public DrinkKioskApp() {
        setTitle("Bubble Tea & Coffee Kiosk");
        setSize(720, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setJMenuBar(buildMenuBar());

        orderPanel = new DrinkOrderPanel(this, order);
        summaryPanel = new SummaryReceiptPanel(this, order);

        mainPanel.add(orderPanel, "ORDER");
        mainPanel.add(summaryPanel, "SUMMARY");

        add(mainPanel);
        setVisible(true);
    }

    public void showPage(String name) {
        cardLayout.show(mainPanel, name);
    }

    public void openSummary() {
        summaryPanel.refreshTable();
        cardLayout.show(mainPanel, "SUMMARY");
    }

    public void resetAll() {
        order.clearOrder();
        orderPanel.resetPanel();
        summaryPanel.resetPanel();
        cardLayout.show(mainPanel, "ORDER");
    }

    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();

        // 1. File (2 submenus)
        JMenu fileMenu = new JMenu("File");
        JMenuItem newOrderItem = new JMenuItem("New Order");
        JMenuItem saveTxtItem = new JMenuItem("Save Receipt (.txt)");
        newOrderItem.addActionListener(e -> resetAll());
        saveTxtItem.addActionListener(e -> {
            if (order.lastReceipt.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete an order first.");
            } else {
                order.saveReceiptTxt(order.lastReceipt);
                JOptionPane.showMessageDialog(this, "Saved to drink_receipt.txt");
            }
        });
        fileMenu.add(newOrderItem);
        fileMenu.add(saveTxtItem);

        // 2. Records (2 submenus)
        JMenu recMenu = new JMenu("Records");
        JMenuItem viewCsvItem = new JMenuItem("View drink_orders.csv");
        JMenuItem clearCsvItem = new JMenuItem("Clear drink_orders.csv");
        viewCsvItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                order.readOrdersCsv(), "Saved Orders", JOptionPane.INFORMATION_MESSAGE));
        clearCsvItem.addActionListener(e -> {
            order.clearCsv();
            JOptionPane.showMessageDialog(this, "drink_orders.csv cleared.");
        });
        recMenu.add(viewCsvItem);
        recMenu.add(clearCsvItem);

        // 3. Promo (2 submenus)
        JMenu promoMenu = new JMenu("Promo");
        JMenuItem applyTea10Item = new JMenuItem("Apply TEA10 (10% Off)");
        JMenuItem resetPromoItem = new JMenuItem("Reset Promo");
        applyTea10Item.addActionListener(e -> {
            summaryPanel.refreshTable();
            summaryPanel.applyPromo();
            showPage("SUMMARY");
        });
        resetPromoItem.addActionListener(e -> summaryPanel.resetPromo());
        promoMenu.add(applyTea10Item);
        promoMenu.add(resetPromoItem);

        // 4. Help (2 submenus)
        JMenu helpMenu = new JMenu("Help");
        JMenuItem pricesItem = new JMenuItem("Sizes & Tax Info");
        JMenuItem aboutItem = new JMenuItem("About Kiosk");
        pricesItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Large cup: +RM2.00 | Toppings: RM1.50 - RM3.00 | Tax: 6%"));
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Bubble Tea & Coffee Kiosk - Contact us for more info.\n Kiosk Manager - 0123456789"));
        helpMenu.add(pricesItem);
        helpMenu.add(aboutItem);

        bar.add(fileMenu);
        bar.add(recMenu);
        bar.add(promoMenu);
        bar.add(helpMenu);
        return bar;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DrinkKioskApp::new);
    }
}