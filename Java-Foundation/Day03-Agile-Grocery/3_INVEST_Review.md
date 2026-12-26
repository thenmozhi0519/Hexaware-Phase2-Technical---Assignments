# Task 3 - INVEST Review

INVEST: a good user story is Independent, Negotiable, Valuable, Estimable, Small and Testable.

## Stories that failed the first check and were rewritten

## INVEST Checklist – Initial Evaluation

| ID | User Story | Independent | Negotiable | Valuable | Estimable | Small | Testable |
|---|---|---|---|---|---|---|---|
| US-01 | View Grocery Categories | Yes | Yes | Yes | Yes | Yes | Yes |
| US-02 | Search Products | Yes | Yes | Yes | Yes | Yes | Yes |
| US-03 | Filter Products by Price | Yes | Yes | Yes | Yes | Yes | Yes |
| US-04 | View Product Details | Yes | Yes | Yes | Yes | Yes | Yes |
| US-05 | Add Products to Cart | Yes | Yes | Yes | Yes | Yes | Yes |
| US-06 | Update Product Quantity | Yes | Yes | Yes | Yes | Yes | Yes |
| US-07 | Remove Products from Cart | Yes | Yes | Yes | Yes | Yes | Yes |
| US-08 | Secure Online Payment | Yes | Yes | Yes | Yes | Yes | Yes |
| US-09 | Place an Order | Yes | Yes | Yes | Yes | Yes | Yes |
| US-10 | View Order Status | **No** | Yes | Yes | Yes | Yes | Yes |
| US-11 | Track Delivery | Yes | Yes | Yes | Yes | Yes | Yes |
| US-12 | Receive Delivery Notifications | Yes | Yes | Yes | Yes | Yes | **No** |

**Failed Stories:**

- US-10 – Independent: Requires order information to display actual order status.
- US-12 – Testable: The notification requirement does not specify when notifications should be sent.

## Rewritten User Stories

### US-10 – Original Story

As a customer, I want to view my order status so that I know its progress.

**Problem:** Depends on order information to display the actual status.

**Rewritten Story:**

As a customer, I want to view the status of an order using its order ID so that I can check its current progress.

### US-12 – Original Story

As a customer, I want to receive delivery notifications so that I stay informed.

**Problem:** It does not clearly specify when notifications should be triggered.

**Rewritten Story:**

As a customer, I want to receive a notification when my order is out for delivery so that I know it will arrive soon.
