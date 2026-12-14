public final class Item {

    private final String sku;

    public Item(String sku) {
        if (sku == null || sku.trim().isEmpty()) {
            throw new IllegalArgumentException("SKU cannot be empty");
        }

        this.sku = sku;
    }

    public String getSku() {
        return sku;
    }
}