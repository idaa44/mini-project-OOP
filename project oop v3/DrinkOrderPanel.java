import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DrinkOrderPanel extends JPanel {
    private JComboBox<DrinkItem> drinkBox;
    private JRadioButton regularBtn, largeBtn;
    private JTextArea descArea;
    private JSpinner qtySpinner;
    private JCheckBox bobaCb, puddingCb, cheeseFoamCb, extraShotCb;
    private JSlider sugarSlider;
    private JLabel sugarLabel;

    private final DrinkItem[] drinks = {
            new TeaDrink("Brown Sugar Milk Tea", 10.50, "Taiwan Tea", "Creamy milk tea with warm brown sugar."),
            new TeaDrink("Matcha Latte", 11.50, "Uji Matcha", "Smooth green tea blended with fresh milk."),
            new TeaDrink("Matcha Mousse Latte", 12.00, "Uji Matcha",
                    "Smooth green tea blended with latte and whipped milk on top."),
            new CoffeeDrink("Caramel Macchiato", 12.00, "Medium Roast", "Rich espresso with milk and caramel drizzle."),
            new CoffeeDrink("Iced Americano", 8.50, "Dark Roast", "Bold black coffee over ice."),
            new CoffeeDrink("Iced Spanish Latte", 9.50, "Boss Bean", "Cold brewed latte with milk.")
    };

    public DrinkOrderPanel(DrinkKioskApp app, OrderManager order) {
        // Tema warna Krim & Coklat Kopi (sama dengan SummaryReceiptPanel)
        Color bgCream = new Color(250, 243, 232);
        Color panelLight = new Color(255, 250, 242);
        Color brownText = new Color(92, 58, 33);
        Color accentBtn = new Color(138, 90, 52);
        Color borderColor = new Color(210, 185, 160);

        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        setBackground(bgCream);

        JLabel title = new JLabel("Drink Selection & Customization", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(brownText);
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(bgCream);

        // Drink & Size Panel
        JPanel drinkSizePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        drinkSizePanel.setBackground(panelLight);
        drinkSizePanel.setBorder(createThemedBorder("Drink & Cup Size", borderColor, brownText));
        drinkBox = new JComboBox<>(drinks);
        drinkBox.setBackground(Color.WHITE);
        drinkBox.setForeground(brownText);
        drinkBox.addActionListener(e -> updateDesc());

        regularBtn = new JRadioButton("Regular (+RM0.00)", true);
        largeBtn = new JRadioButton("Large (+RM2.00)");
        regularBtn.setOpaque(false);
        largeBtn.setOpaque(false);
        regularBtn.setForeground(brownText);
        largeBtn.setForeground(brownText);

        ButtonGroup sizeGroup = new ButtonGroup();
        sizeGroup.add(regularBtn);
        sizeGroup.add(largeBtn);

        drinkSizePanel.add(drinkBox);
        drinkSizePanel.add(regularBtn);
        drinkSizePanel.add(largeBtn);
        center.add(drinkSizePanel);

        // Drink description Text Area
        descArea = new JTextArea(3, 35);
        descArea.setEditable(false);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setBackground(bgCream);
        descArea.setForeground(brownText);
        descArea.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        updateDesc();

        descArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(DrinkOrderPanel.this, descArea.getText(),
                        "Drink Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        JPanel descPanel = new JPanel(new BorderLayout());
        descPanel.setBackground(panelLight);
        descPanel.setBorder(createThemedBorder("Drink Details (Click for popup)", borderColor, brownText));
        descPanel.add(new JScrollPane(descArea), BorderLayout.CENTER);
        center.add(descPanel);

        // Quantity and Sugar level
        JPanel qtySugarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        qtySugarPanel.setBackground(panelLight);
        qtySugarPanel.setBorder(createThemedBorder("Quantity & Sugar Level", borderColor, brownText));
        qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        sugarSlider = new JSlider(0, 100, 50);
        sugarSlider.setMajorTickSpacing(25);
        sugarSlider.setPaintTicks(true);
        sugarSlider.setPaintLabels(true);
        sugarSlider.setOpaque(false);
        sugarSlider.setForeground(brownText);
        sugarLabel = new JLabel("50%");
        sugarLabel.setForeground(brownText);
        sugarSlider.addChangeListener(e -> sugarLabel.setText(sugarSlider.getValue() + "%"));

        JLabel qtyLbl = new JLabel("Qty (1-10): ");
        qtyLbl.setForeground(brownText);
        JLabel sugarTitleLbl = new JLabel("   Sugar: ");
        sugarTitleLbl.setForeground(brownText);

        qtySugarPanel.add(qtyLbl);
        qtySugarPanel.add(qtySpinner);
        qtySugarPanel.add(sugarTitleLbl);
        qtySugarPanel.add(sugarSlider);
        qtySugarPanel.add(sugarLabel);
        center.add(qtySugarPanel);

        // Toppings & Add-on Choices
        JPanel topPanel = new JPanel(new GridLayout(2, 2, 8, 4));
        topPanel.setBackground(panelLight);
        topPanel.setBorder(createThemedBorder("Toppings & Add-ons", borderColor, brownText));
        bobaCb = new JCheckBox("Black Boba (+RM1.50)");
        puddingCb = new JCheckBox("Egg Pudding (+RM2.00)");
        cheeseFoamCb = new JCheckBox("Cheese Foam (+RM2.50)");
        extraShotCb = new JCheckBox("Extra Shot (+RM3.00)");

        for (JCheckBox cb : new JCheckBox[] { bobaCb, puddingCb, cheeseFoamCb, extraShotCb }) {
            cb.setOpaque(false);
            cb.setForeground(brownText);
            topPanel.add(cb);
        }
        center.add(topPanel);

        add(center, BorderLayout.CENTER);

        JButton nextBtn = new JButton("Proceed to Summary >>");
        nextBtn.setBackground(accentBtn);
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setOpaque(true);
        nextBtn.setBorderPainted(false);
        nextBtn.setFocusPainted(false);
        nextBtn.addActionListener(e -> {
            DrinkItem chosen = (DrinkItem) drinkBox.getSelectedItem();
            if (chosen != null) {
                order.drinkName = chosen.getName();
                order.drinkPrice = chosen.getBasePrice();
            }
            if (largeBtn.isSelected()) {
                order.cupSize = "Large";
                order.sizeExtra = 2.00;
            } else {
                order.cupSize = "Regular";
                order.sizeExtra = 0.00;
            }

            order.quantity = (Integer) qtySpinner.getValue();
            order.sugarLevel = sugarSlider.getValue();
            order.toppings.clear();
            order.toppingPrices.clear();

            if (bobaCb.isSelected()) {
                order.toppings.add("Black Boba");
                order.toppingPrices.add(1.50);
            }
            if (puddingCb.isSelected()) {
                order.toppings.add("Egg Pudding");
                order.toppingPrices.add(2.00);
            }
            if (cheeseFoamCb.isSelected()) {
                order.toppings.add("Cheese Foam");
                order.toppingPrices.add(2.50);
            }
            if (extraShotCb.isSelected()) {
                order.toppings.add("Extra Shot");
                order.toppingPrices.add(3.00);
            }

            app.openSummary();
        });

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(bgCream);
        bottom.add(nextBtn);
        add(bottom, BorderLayout.SOUTH);
    }

    private TitledBorder createThemedBorder(String title, Color lineColor, Color textColor) {
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(lineColor, 1), title);
        border.setTitleColor(textColor);
        border.setTitleFont(new Font("SansSerif", Font.BOLD, 12));
        return border;
    }

    private void updateDesc() {
        DrinkItem chosen = (DrinkItem) drinkBox.getSelectedItem();
        if (chosen != null) {
            descArea.setText(chosen.getInfo());
        }
    }

    public void resetPanel() {
        drinkBox.setSelectedIndex(0);
        regularBtn.setSelected(true);
        updateDesc();
        qtySpinner.setValue(1);
        bobaCb.setSelected(false);
        puddingCb.setSelected(false);
        cheeseFoamCb.setSelected(false);
        extraShotCb.setSelected(false);
        sugarSlider.setValue(50);
        sugarLabel.setText("50%");
    }
}