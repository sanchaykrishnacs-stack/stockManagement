public class ValidationTest {

    public static void main(String[] args) {

        int passed = 0;
        int failed = 0;

        // Test 1: Valid stock movement
        try {
            Item item = new Item("SKU-001");

            StockMovement movement = new StockMovement(
                "MOVEMENT-TEST-001",
                item,
                StockMovement.Direction.IN,
                10,
                "WH-A"
            );

            System.out.println("T01 Normal input: PASS");
            passed++;

        } catch (Exception e) {
            System.out.println("T01 Normal input: FAIL");
            failed++;
        }

        // Test 2: Empty movement ID
        try {
            Item item = new Item("SKU-001");

            new StockMovement(
                "",
                item,
                StockMovement.Direction.IN,
                10,
                "WH-A"
            );

            System.out.println("T02 Empty ID: FAIL");
            failed++;

        } catch (IllegalArgumentException e) {
            System.out.println("T02 Empty ID: PASS");
            passed++;
        }

        // Test 3: Invalid quantity
        try {
            Item item = new Item("SKU-001");

            new StockMovement(
                "MOVEMENT-TEST-003",
                item,
                StockMovement.Direction.OUT,
                0,
                "WH-A"
            );

            System.out.println("T03 Invalid quantity: FAIL");
            failed++;

        } catch (IllegalArgumentException e) {
            System.out.println("T03 Invalid quantity: PASS");
            passed++;
        }

        System.out.println("----------------------");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}