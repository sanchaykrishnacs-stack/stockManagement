public final class StockMovement {

    public enum Direction {
        IN, OUT
    }

    private final String movementId;
    private final Item item;
    private final Direction direction;
    private final int quantity;
    private final String warehouse;

    public StockMovement(String movementId, Item item,
                         Direction direction, int quantity,
                         String warehouse) {

        if (movementId == null || movementId.trim().isEmpty()) {
            throw new IllegalArgumentException("Movement ID is required");
        }

        if (item == null || direction == null) {
            throw new IllegalArgumentException("Item and direction are required");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        if (warehouse == null || warehouse.trim().isEmpty()) {
            throw new IllegalArgumentException("Warehouse is required");
        }

        this.movementId = movementId;
        this.item = item;
        this.direction = direction;
        this.quantity = quantity;
        this.warehouse = warehouse;
    }

    public String getMovementId() {
        return movementId;
    }

    public Item getItem() {
        return item;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getWarehouse() {
        return warehouse;
    }
}