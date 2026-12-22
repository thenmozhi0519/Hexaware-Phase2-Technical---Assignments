# Task 3 - INVEST Review

INVEST: a good user story is Independent, Negotiable, Valuable, Estimable, Small and Testable.

## Stories that failed the first check and were rewritten

| Draft story | Which INVEST letters failed and why | Rewritten story |
|---|---|---|
| As a customer, I want search to be fast and user-friendly. | Testable: "fast" and "user-friendly" cannot be checked. Estimable: the team cannot size it. | US-01: As a customer, I want to search for a product by name, so that I can find the item quickly. Acceptance criteria now say results appear within 2 seconds and a "No products found" message is shown when nothing matches. |
| As a customer, I want a discount coupon, so that I save money. (to be built after the payment story is finished) | Independent: it depends on the payment story, so it cannot be built or tested alone. | US-06: As a customer, I want to apply a coupon code in my cart, so that the discount is reflected in my total. The discount is calculated in the cart, so it does not depend on the payment gateway. |
| As a customer, I want to track everything about my order. | Small: too big for one sprint. Estimable: "everything" is not clear. Testable: no clear end. | US-10: As a customer, I want to see my order status (packed, out for delivery, delivered), so that I know when it will arrive. The extra ideas (live map, delay alerts) were moved to later stories. |

## INVEST check of all 12 final stories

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
| US-10 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-11 | Yes | Yes | Yes | Yes | Yes | Yes |
| US-12 | Yes | Yes | Yes | Yes | Yes | Yes |

Note: US-10 needs US-11 to show real data. They are still independent enough to build in the same sprint, and US-10 can be tested with test data.
