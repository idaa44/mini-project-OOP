import javax.swing.*;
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
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JLabel title = new JLabel("Drink Selection & Customization", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        // Drink & Size Panel
        JPanel drinkSizePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        drinkSizePanel.setBorder(BorderFactory.createTitledBorder("Drink & Cup Size"));
        drinkBox = new JComboBox<>(drinks);
        drinkBox.addActionListener(e -> updateDesc());

        regularBtn = new JRadioButton("Regular (+RM0.00)", true);
        largeBtn = new JRadioButton("Large (+RM2.00)");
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
        updateDesc();

        descArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(DrinkOrderPanel.this, descArea.getText(),
                        "Drink Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        JPanel descPanel = new JPanel(new BorderLayout());
        descPanel.setBorder(BorderFactory.createTitledBorder("Drink Details (Click for popup)"));
        descPanel.add(new JScrollPane(descArea), BorderLayout.CENTER);
        center.add(descPanel);

        // Quantity and Sugar level
        JPanel qtySugarPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        qtySugarPanel.setBorder(BorderFactory.createTitledBorder("Quantity & Sugar Level"));
        qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        sugarSlider = new JSlider(0, 100, 50);
        sugarSlider.setMajorTickSpacing(25);
        sugarSlider.setPaintTicks(true);
        sugarSlider.setPaintLabels(true);
        sugarLabel = new JLabel("50%");
        sugarSlider.addChangeListener(e -> sugarLabel.setText(sugarSlider.getValue() + "%"));

        qtySugarPanel.add(new JLabel("Qty (1-10): "));
        qtySugarPanel.add(qtySpinner);
        qtySugarPanel.add(new JLabel("   Sugar: "));
        qtySugarPanel.add(sugarSlider);
        qtySugarPanel.add(sugarLabel);
        center.add(qtySugarPanel);

        // Toppings & Add-on Choices
        JPanel topPanel = new JPanel(new GridLayout(2, 2, 8, 4));
        topPanel.setBorder(BorderFactory.createTitledBorder("Toppings & Add-ons"));
        bobaCb = new JCheckBox("Black Boba (+RM1.50)");
        puddingCb = new JCheckBox("Egg Pudding (+RM2.00)");
        cheeseFoamCb = new JCheckBox("Cheese Foam (+RM2.50)");
        extraShotCb = new JCheckBox("Extra Shot (+RM3.00)");
        topPanel.add(bobaCb);
        topPanel.add(puddingCb);
        topPanel.add(cheeseFoamCb);
        topPanel.add(extraShotCb);
        center.add(topPanel);

        add(center, BorderLayout.CENTER);

        JButton nextBtn = new JButton("Proceed to Summary >>");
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
        bottom.add(nextBtn);
        add(bottom, BorderLayout.SOUTH);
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