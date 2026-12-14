import java.util.List;

public class Main {

    public static void main(String[] args) {

        String filePath = "data/mock-input.csv";

        try {
            List<StockMovement> movements =
                    CsvStockLoader.load(filePath);

            System.out.println("STOCK MANAGEMENT SYSTEM");
            System.out.println("-----------------------");

            for (StockMovement movement : movements) {

                System.out.println(
                    "Movement ID: " + movement.getMovementId()
                    + " | SKU: " + movement.getItem().getSku()
                    + " | Direction: " + movement.getDirection()
                    + " | Quantity: " + movement.getQuantity()
                    + " | Warehouse: " + movement.getWarehouse()
                );
            }

            System.out.println("-----------------------");
            System.out.println("Total movements: " + movements.size());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}