# Test Scenarios

| ID | Module | Scenario | Type |
|---|---|---|---|
| TS01 | Login | Login with valid credentials | Positive |
| TS02 | Login | Login with invalid password | Negative |
| TS03 | Login | Submit with blank username | Negative |
| TS04 | Login | Submit with blank password | Negative |
| TS05 | Login | Login with locked-out user | Negative |
| TS06 | Products | Verify products are displayed | Functional |
| TS07 | Products | Verify product name, price and image | UI |
| TS08 | Products | Sort products by price low to high | Functional |
| TS09 | Cart | Add one product to cart | Positive |
| TS10 | Cart | Add multiple products to cart | Positive |
| TS11 | Cart | Remove product from inventory page | Functional |
| TS12 | Cart | Remove product from cart page | Functional |
| TS13 | Cart | Verify cart badge count | Functional |
| TS14 | Checkout | Continue checkout with valid details | Positive |
| TS15 | Checkout | Submit checkout with blank first name | Negative |
| TS16 | Checkout | Submit checkout with blank last name | Negative |
| TS17 | Checkout | Submit checkout with blank postal code | Negative |
| TS18 | Checkout | Complete an order | End-to-end |
| TS19 | Navigation | Navigate back from cart to products | Navigation |
| TS20 | Logout | Logout from the application | Functional |
