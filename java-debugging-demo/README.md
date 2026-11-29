# Java Debugging Demo

Two plain Java programs. No dependencies, no server. Each one has a `main` method and reads its input from a CSV file on the classpath.

| Program | Main class | Input |
|---|---|---|
| Batch discount | `org.learningfromexperience.demo.java.batch.BatchDiscountApp` | `src/main/resources/batch/orders.csv` (1,000 orders) |
| Transaction import | `org.learningfromexperience.demo.java.imports.TransactionImportApp` | `src/main/resources/imports/transactions.csv` (200 transactions) |

Run a program from the IDE: right-click the main class, then **Run As** (or **Debug As**) → **Java Application**.

## Business rules

These are the requirements the programs are meant to follow.

**Batch discount**
- Each order belongs to a membership tier: `GOLD`, `SILVER` or `STANDARD`.
- The discount is 15% for GOLD, 10% for SILVER and 5% for STANDARD.
- Payable amount = merchandise total minus discount.
- At the end, the program prints the totals and the invoices that customer service asked to review.

**Transaction import**
- The input is a standard CSV file (RFC 4180) with a header line. Fields may be quoted.
- Every transaction in the file must be imported.
- At the end, the program prints how many records it read and imported, and the total amount.
