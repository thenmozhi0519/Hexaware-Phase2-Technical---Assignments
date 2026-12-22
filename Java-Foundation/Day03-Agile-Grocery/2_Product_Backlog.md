# Task 2 - Epics and User Stories (FreshBasket)

User story format: As a (role), I want (goal), so that (benefit).

## Epics

| Epic | Description |
|---|---|
| E1 - Browse and Search | Help customers find the products they want |
| E2 - Cart and Checkout | Let customers collect items, apply offers and pay |
| E3 - Delivery and Tracking | Let customers pick a delivery slot and follow the order until it arrives |

## Prioritised product backlog

Priority uses MoSCoW (Must have, Should have, Could have). Points use the Fibonacci scale, explained in 5_Estimation.md.

| ID | Epic | User story | Priority | Points |
|---|---|---|---|---|
| US-01 | E1 | As a customer, I want to search for a product by name, so that I can find the item quickly. | Must | 5 |
| US-03 | E1 | As a customer, I want to see the product photo, price, weight and stock status, so that I can decide before adding it to my cart. | Must | 2 |
| US-05 | E2 | As a customer, I want to add and remove items in my cart and see the total with delivery charge, so that I know what I am buying and paying. | Must | 3 |
| US-07 | E2 | As a customer, I want to pay using UPI, card or cash on delivery, so that I can pay in the way I prefer. | Must | 8 |
| US-09 | E3 | As a customer, I want to choose a delivery time slot, so that I am at home when the order arrives. | Must | 5 |
| US-10 | E3 | As a customer, I want to see my order status (packed, out for delivery, delivered), so that I know when it will arrive. | Must | 5 |
| US-11 | E3 | As a delivery partner, I want to update the order status from my phone, so that the customer always sees the correct status. | Must | 5 |
| US-02 | E1 | As a customer, I want to filter products by category and price, so that I can narrow down my choices. | Should | 3 |
| US-06 | E2 | As a customer, I want to apply a coupon code in my cart, so that the discount is reflected in my total. | Should | 5 |
| US-08 | E2 | As a customer, I want to receive an order confirmation by SMS and email, so that I know my order is placed. | Should | 3 |
| US-04 | E1 | As a customer, I want to save items to a favourites list, so that I can reorder them quickly next time. | Could | 2 |
| US-12 | E3 | As a customer, I want to rate the delivery after it arrives, so that the store can improve its service. | Could | 2 |

Total backlog size: 48 story points.

## Why this priority

- Must have: without these, a customer cannot search, buy, pay and receive an order. US-11 is Must because US-10 (tracking) cannot work if the delivery partner cannot update the status.
- Should have: important and valuable, but the app can launch without them (filters, coupons, confirmation messages).
- Could have: nice to have if time is left (favourites, delivery rating).
- Won't have in this release: voice search and subscription plans. They are out of scope for the first release.
