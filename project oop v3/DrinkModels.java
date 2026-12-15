abstract class DrinkItem {
    protected String name;
    protected double basePrice;
    protected String description;

    public DrinkItem(String name, double basePrice, String description) {
        this.name = name;
        this.basePrice = basePrice;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public abstract String getCategory();

    public String getInfo() {
        return "[" + getCategory() + "] " + name
                + " - RM" + String.format("%.2f", basePrice)
                + "\n" + description;
    }

    @Override
    public String toString() {
        return name + " (RM" + String.format("%.2f", basePrice) + ")";
    }
}

class TeaDrink extends DrinkItem {
    private String teaOrigin;

    public TeaDrink(String name, double basePrice, String teaOrigin, String description) {
        super(name, basePrice, description);
        this.teaOrigin = teaOrigin;
    }

    @Override
    public String getCategory() {
        return "Bubble Tea - " + teaOrigin;
    }
}

class CoffeeDrink extends DrinkItem {
    private String roastType;

    public CoffeeDrink(String name, double basePrice, String roastType, String description) {
        super(name, basePrice, description);
        this.roastType = roastType;
    }

    @Override
    public String getCategory() {
        return "Coffee - " + roastType;
    }
}