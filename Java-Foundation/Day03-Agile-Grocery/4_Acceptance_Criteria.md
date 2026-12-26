# 4. Acceptance Criteria

## Introduction

Acceptance Criteria define the conditions that must be satisfied for a User Story to be considered complete.

We use the Given / When / Then format.

- **Given:** The initial condition.
- **When:** The action performed.
- **Then:** The expected result.

## Story 1 – US-02: Search Products

**Given:** The customer opens the grocery application.

**When:** The customer enters "Milk" in the search bar.

**Then:** The application should display matching milk products.

**Negative Scenario:**

**Given:** The customer enters a product name that does not exist.

**When:** The search is performed.

**Then:** The application should display "No products found."

## Story 2 – US-05: Add Products to Cart

**Given:** The customer is viewing available grocery products.

**When:** The customer clicks the Add to Cart option.

**Then:** The selected product should be added to the shopping cart.

## Story 3 – US-08: Secure Online Payment

**Given:** The customer has products in the cart and proceeds to checkout.

**When:** The customer completes a valid payment.

**Then:** The application should display payment confirmation.

## Story 4 – US-10: View Order Status

**Given:** The customer has placed an order with a valid order ID.

**When:** The customer opens the order status page.

**Then:** The application should display the current order status.

## Story 5 – US-12: Receive Delivery Notifications

**Given:** The customer's order status changes to Out for Delivery.

**When:** The delivery status is updated.

**Then:** The customer should receive a delivery notification.

## Conclusion

Acceptance Criteria help the development team understand the expected behaviour of each feature and provide clear conditions for testing.
