import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CsvStockLoader {

    public static List<StockMovement> load(String filePath)
            throws IOException {

        List<StockMovement> movements = new ArrayList<>();
        Set<String> movementIds = new HashSet<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String line = reader.readLine(); // Skip header

            if (line == null) {
                throw new IOException("Input file is empty");
            }

            int lineNumber = 1;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] fields = line.split(",", -1);

                if (fields.length != 5) {
                    throw new IOException(
                        "Invalid data at line " + lineNumber);
                }

                String movementId = fields[0].trim();
                String sku = fields[1].trim();
                String directionText = fields[2].trim();
                String quantityText = fields[3].trim();
                String warehouse = fields[4].trim();

                if (!movementIds.add(movementId)) {
                    throw new IOException(
                        "Duplicate movement ID: " + movementId);
                }

                try {
                    Item item = new Item(sku);

                    StockMovement.Direction direction =
                        StockMovement.Direction.valueOf(
                            directionText.toUpperCase());

                    int quantity = Integer.parseInt(quantityText);

                    StockMovement movement = new StockMovement(
                        movementId, item, direction,
                        quantity, warehouse);

                    movements.add(movement);

                } catch (IllegalArgumentException e) {
                    throw new IOException(
                        "Invalid data at line " + lineNumber
                        + ": " + e.getMessage());
                }
            }
        }

        return movements;
    }
}