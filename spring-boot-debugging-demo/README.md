# Spring Boot Debugging Demo

A small Spring Boot application: REST endpoints, JPA with an in-memory H2 database, and one browser page to send the requests.

- **Main class:** `org.learningfromexperience.demo.boot.DebuggingDemoApplication`
- **Browser page:** http://localhost:8085/
- **Data:** H2 in memory. It is filled at start-up and again by **Reset demo data** on the page (`POST /api/demo/reset`).

Start it from the IDE: right-click the main class, then **Run As** (or **Debug As**) → **Java Application**. Only one instance can use port 8085.

## Business rules

These are the requirements the application is meant to follow.

**Shipping quote**
- Merchandise subtotal = quantity × unit price.
- A percentage discount is applied to the subtotal.
- Shipping is free when the merchandise subtotal is ₹500 or more; otherwise it costs ₹50.

**Product code check**
- A valid product code has the form `SKU-` followed by three digits, for example `SKU-208`.
- Codes are accepted in any letter case and with surrounding spaces.

**Loyalty points**
- Customers earn 10 points per ₹100 of eligible amount, in proportion: ₹250 earns 25 points.
- The rate comes from `loyalty.points-per-hundred` in `application.properties`.

**Order confirmation**
- Confirming an order marks it as confirmed.
- An audit entry is written for each confirmation. Writing the audit entry is best effort: when it fails, the confirmation must still succeed.

**Checkout**
- Each checkout request carries a request key chosen by the client.
- A request repeated with the same request key (for example by a network retry) must not create a second order; it returns the order that already exists.

**Regional price**
- Each product has its own price per region (`EAST`, `WEST`).
- Prices are cached after the first lookup. A cached price must never be returned for another region.

**Stock order**
- Stock levels come from the warehouse system (`WarehouseClient`; in this demo its responses are files under `src/main/resources/warehouse/`).
- An order is reserved when the warehouse reports at least the requested quantity; otherwise the answer is HTTP 409 "Out of stock".

**Membership tier**
- The tiers and their minimum points are configured in `application.properties` (`membership.tiers`).
- A member gets the **highest** tier whose minimum they reach: GOLD from 1,000 points, SILVER from 500, BRONZE below that.
- A member's points are the sum of their point entries.

**Shop orders** (products, orders and order lines in the database)
- An order is placed as a whole: its lines are saved and the stock of every line is reserved. When one item is out of stock, the answer is HTTP 409 and **nothing** is kept: no order, no stock taken.
- An order's invoice lists every line with its product name, quantity, unit price and amount.
- The order history lists a customer's orders with item count and total; one request should need only a few database queries, whatever the number of orders.

## Endpoints

| Method | Path | Body |
|---|---|---|
| POST | `/api/quotes` | `{"quantity":2,"unitPrice":300.00,"discountPercent":20}` |
| POST | `/api/fulfillment/validate` | `{"sku":"SKU-208","quantity":1}` |
| POST | `/api/orders/{orderId}/confirm` | none |
| GET | `/api/orders/{orderId}` | none |
| POST | `/api/checkout` | `{"customerId":"CUST-500","requestKey":"checkout-0001"}` |
| GET | `/api/customers/{customerId}/orders` | none |
| GET | `/api/prices/{productCode}?region=EAST` | none |
| POST | `/api/stock-orders` | `{"sku":"SKU-311","quantity":5}` |
| GET | `/api/members/{memberId}/tier` | none |
| POST | `/api/shop/orders` | `{"customerId":"CUST-700","items":[{"sku":"KB-100","quantity":1},{"sku":"MS-200","quantity":3}]}` |
| GET | `/api/shop/customers/{customerId}/orders` | none |
| GET | `/api/shop/products` | none (stock per product) |
| GET | `/api/shop/orders/{orderNumber}` | none |
| GET | `/api/shop/orders/{orderNumber}/invoice` | none |
| GET | `/api/shop/customers/{customerId}/order-history` | none |
| POST | `/api/demo/reset` | none (also empties the price cache) |

## Tests

`LoyaltyPointsServiceTest` is tagged `demo-failing`. The Maven build skips that tag, so `mvn clean install` succeeds. Run the test from the IDE: right-click the class, then **Run As** (or **Debug As**) → **JUnit Test**.
