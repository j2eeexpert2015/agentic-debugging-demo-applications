# Scenarios

Each scenario starts from a symptom that a user would report. The prompt gives the agent the symptom only.

How to run a scenario:

1. Start only the application the scenario needs. Stop any other run of it first.
2. Give the agent the prompt exactly as written.
3. For a browser scenario, let the agent set its breakpoints first, then click the button on the page.
4. For a Spring Boot scenario, click **Reset demo data** on the page before you start.

## Java Debugging Demo

### 1. Wrong discount in a batch

- **Start:** `BatchDiscountApp`
- **What you see:** the review list shows CUST-0427 with a smaller discount than the customers around it.

> A batch of 1,000 orders runs, but customer CUST-0427 gets the wrong discount. Debug it and find out why. Don't modify the code.

### 2. Missing transaction after import

- **Start:** `TransactionImportApp`
- **What you see:** 200 records read, 199 imported, and no error.

> The transaction import finishes without errors, but one record is missing from the result. Debug it and find out what happened to it. Don't modify the code.

## Spring Boot Debugging Demo

Start `DebuggingDemoApplication` and open http://localhost:8085/.

### 3. Shipping charged on a free-shipping order

- **Trigger:** card **Shipping quote**, default values, **Get quote**
- **What you see:** a shipping charge of 50.00 on a subtotal of 600.00.

> An order qualifies for free shipping, but the application charges a shipping fee. Start a debug session, investigate the problem using the IDE debugger, and identify the root cause. Do not modify the code.

### 4. Valid product code rejected

- **Trigger:** card **Product code check**, default values, **Check product**
- **What you see:** HTTP 400 for `SKU-208`.

> The application rejects SKU-208 with HTTP 400, although it's a valid product code. Debug the request and find out why. Don't modify the code.

### 5. Failing loyalty points test

- **Trigger:** the JUnit test `LoyaltyPointsServiceTest` (run it from the IDE)
- **What you see:** the test fails.

> The test LoyaltyPointsServiceTest fails. Run it in debug mode and explain what's wrong. Don't modify the code.

### 6. Order confirmation fails

- **Trigger:** card **Order confirmation**, order `ORD-1001`, **Confirm order**, then **Show order**
- **What you see:** HTTP 500, and the order is still not confirmed.

> I tried to confirm an order, but it failed and the order is still unconfirmed. Debug it and find out why. Don't modify the code.

### 7. Two orders after a retry

- **Trigger:** card **Checkout**, default values, **Place order**, then **Show customer's orders**
- **What you see:** two orders for CUST-500 with the same request key.

> A customer placed one order, but two orders appeared after a network retry. Debug checkout and explain why. Don't modify the code.

### 8. Wrong price in one region

- **Trigger:** **Reset demo data**. Card **Regional price**: product `P-208`, region `EAST`, **Show price**. Then change the region to `WEST` and click **Show price** again.
- **What you see:** WEST shows 499.00, the same as EAST. Its price is 549.00.

> Product P-208 shows the same price in the WEST region as in EAST, but WEST has its own price. Debug it with the Eclipse debugger and find out why. Don't modify the code.

### 9. Out of stock although the warehouse has stock

- **Trigger:** card **Stock order**, product `SKU-311`, quantity 5, **Place order**. (`SKU-310` works.)
- **What you see:** HTTP 409 "Out of stock", although the warehouse holds 1,200 units of SKU-311.

> Ordering 5 units of SKU-311 fails with "Out of stock", but the warehouse has 1,200 units. Debug it with the Eclipse debugger and find out why. Don't modify the code.

### 10. Wrong membership tier

- **Trigger:** card **Membership tier**, member `M-1001`, **Show tier**.
- **What you see:** 1,000 points and tier SILVER.

> Member M-1001 has 1,000 points, which should make them GOLD, but the application says SILVER. Debug it with the Eclipse debugger and find out why. Don't modify the code.

### 11. Order failed, but it still shows as placed

- **Trigger:** **Reset demo data**. Card **Shop order**: customer `CUST-700`, items `KB-100:1, MS-200:3`, **Place order**, then **Show customer's orders**.
- **What you see:** HTTP 409 "Out of stock: MS-200", yet the customer's order list shows the order with status PLACED. **Show stock** also shows one keyboard taken from stock.

> A customer's order failed with "Out of stock", but the order still appears in their order list as placed. Debug it with the Eclipse debugger and find out why. Don't modify the code.

### 12. Invoice download fails

- **Trigger:** card **Order invoice**, order `SO-5001`, **Show order** (works), then **Download invoice**.
- **What you see:** HTTP 500 for the invoice, although the order itself opens.

> Order SO-5001 opens fine, but downloading its invoice fails with HTTP 500. Debug it with the Eclipse debugger and find out why. Don't modify the code.

### 13. Order history runs dozens of queries

- **Trigger:** card **Order history**, customer `CUST-900`, **Show history**.
- **What you see:** the history of 40 orders. The response looks right; the problem is the number of database queries behind it.

> Our DBA reports that one request for the order history of customer CUST-900 runs about 41 database queries. Debug it with the Eclipse debugger and find out where they come from. Don't modify the code.
