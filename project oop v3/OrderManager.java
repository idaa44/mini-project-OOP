import java.io.*; //reading and writing files
import java.util.ArrayList; //storing lists
import java.util.List;

//declare variable
public class OrderManager {
    public String drinkName = "";
    public double drinkPrice = 0.0;
    public String cupSize = "Regular";
    public double sizeExtra = 0.0;
    public int quantity = 1;
    public int sugarLevel = 50;
    public List<String> toppings = new ArrayList<>();
    public List<Double> toppingPrices = new ArrayList<>();
    public String customerName = "";
    public String lastReceipt = "";

    private final List<String> orderHistory = new ArrayList<>();
    private final String csvFile = "drink_orders.csv";
    private final String txtFile = "drink_receipt.txt";

    //reset order to defaults (New Order)
    public void clearOrder() {
        drinkName = "";
        drinkPrice = 0.0;
        cupSize = "Regular";
        sizeExtra = 0.0;
        quantity = 1;
        sugarLevel = 50;
        toppings.clear();
        toppingPrices.clear();
        customerName = "";
    }

    //save order to CSV file
    public void saveOrder(String name, double total) {
        this.customerName = name;
        String cleanName = name.replace(",", " ");
        String cleanDrink = drinkName.replace(",", " ");
        String row = cleanName + "," + cleanDrink + "," + cupSize + ","
                + quantity + "," + sugarLevel + "%," + String.format("%.2f", total);

        orderHistory.add(row);

        //store in list (dissapear after program closes)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(csvFile, true))) {
            bw.write(row);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving CSV: " + e.getMessage());
        }
    }

    //stores in lastReceipt, then add to TXT file
    public void saveReceiptTxt(String text) {
        this.lastReceipt = text;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(txtFile, true))) {
            bw.write(text);
            bw.newLine();
            bw.write("--------------------------------------------------");
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error saving TXT: " + e.getMessage());
        }
    }

    //read CSV
    public String readOrdersCsv() {
        StringBuilder sb = new StringBuilder();
        File file = new File(csvFile);
        if (!file.exists()) {
            return "No saved orders yet.";
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    sb.append(line).append("\n");
                }
            }
        } catch (IOException e) {
            return "Error reading CSV: " + e.getMessage();
        }
        return sb.length() == 0 ? "No saved orders yet." : sb.toString();
    }

    //empty both orderHistory and the CSV file
    public void clearCsv() {
        orderHistory.clear();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(csvFile))) {
            bw.write("");
        } catch (IOException e) {
            System.out.println("Error clearing CSV: " + e.getMessage());
        }
    }
}