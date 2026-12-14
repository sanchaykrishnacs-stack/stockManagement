STOCK ENTITY MODELLING PROJECT

1. Project Description

This project is a Java-based application that models stock items and stock movements in a warehouse.

2. Technologies Used

- Java
- Eclipse IDE
- CSV file

3. Project Files

- Item.java
- StockMovement.java
- CsvStockLoader.java
- Main.java
- ValidationTest.java
- mock-input.csv

4. Input Data

The input file contains 24 synthetic stock movement records.

5. Validation

The application checks:

- Valid stock movement input.
- Missing or empty movement ID.
- Invalid quantity.

6. Assumptions

- Each movement has a unique movement ID.
- SKU identifies an item.
- Direction must be IN or OUT.
- Quantity must be greater than zero.
- Warehouse name cannot be empty.

7. Limitations

- Uses CSV input.
- Does not use a database.
- Does not provide a graphical user interface.
- CSV parser does not support quoted fields.

8. How to Run

1. Open the project in Eclipse.
2. Open Main.java.
3. Right-click and select Run As.
4. Choose Java Application.

9. Sample Data

All supplied sample records are synthetic. No real customer or confidential data is used.