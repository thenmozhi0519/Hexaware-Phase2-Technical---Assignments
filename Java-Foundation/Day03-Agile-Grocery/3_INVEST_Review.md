# 3. INVEST Checklist Review

## Introduction

INVEST is a checklist used to evaluate the quality of User Stories.

INVEST stands for:

- **I – Independent:** The story should be independent of other stories.
- **N – Negotiable:** Details can be discussed and refined.
- **V – Valuable:** The story should provide value to the customer.
- **E – Estimable:** The effort required should be understandable.
- **S – Small:** The story should be small enough to complete.
- **T – Testable:** The story should have clear conditions for testing.

## INVEST Evaluation of All 12 User Stories

| ID | Independent | Negotiable | Valuable | Estimable | Small | Testable |
|---|---|---|---|---|---|---|
| US-01 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-02 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-03 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-04 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-05 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-06 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-07 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-08 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-09 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-10 | No | Yes | Yes | Yes | Yes | Yes |
| US-11 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-12 | Yes | Yes | Yes | Yes | Yes | No |

## Stories That Failed INVEST

### 1. US-10 – View Order Status

**Original User Story:**

As a customer, I want to view my order status so that I know its progress.

**Failed Criterion:** Independent

**Reason:** Displaying the actual order status requires order information from the order management functionality.

**Rewritten User Story:**

As a customer, I want to view the status of an order using its order ID so that I can check its current progress.

### 2. US-12 – Receive Delivery Notifications

**Original User Story:**

As a customer, I want to receive delivery notifications so that I stay informed.

**Failed Criterion:** Testable

**Reason:** The original story does not clearly specify when a notification should be triggered.

**Rewritten User Story:**

As a customer, I want to receive a notification when my order is out for delivery so that I know it will arrive soon.

## Conclusion

The INVEST checklist helped identify areas where User Stories needed improvement. Two stories were rewritten to make their requirements clearer and more specific.
