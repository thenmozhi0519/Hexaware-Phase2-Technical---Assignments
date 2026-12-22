# Task 5 - Estimation with Story Points and Planning Poker

## Story points versus hours

An hour estimate says how long one person will take, and it changes from person to person. A story point says how big the work is compared with other stories, counting effort, complexity and risk together. A senior and a junior developer may need different hours for the same story, but they can still agree that it is "a 5". Points stay stable, and the team's velocity (points finished per sprint) gives the real time forecast.

## Scale

Fibonacci scale: 1, 2, 3, 5, 8, 13. The gaps grow because bigger work is harder to estimate exactly. Anything bigger than 8 is split into smaller stories.

## Reference story

Reference story: US-05 (add and remove items in the cart) = 3 points.

Why this story: every team member knows how a shopping cart works, it needs a normal screen and simple logic, and it has no outside system to connect to. Every other story is compared with it: "is this bigger or smaller than the cart, and by how much?"

## Planning Poker round (simulated team of five developers)

Each member picks a card privately, all cards are shown together, and the highest and lowest voters explain their reasons.

| Story | Round 1 votes | Discussion | Final |
|---|---|---|---|
| US-07 Pay for the order | 5, 8, 8, 13, 8 | The member who voted 13 pointed out card security rules and handling failed payments. The member who voted 5 assumed a ready-made payment gateway SDK would be used. The team agreed that the SDK is used but failure handling and testing still take effort. | 8 |
| US-06 Coupon code | 3, 5, 8, 5, 5 | The member who voted 8 was thinking about rules such as expiry, minimum order value and one use per customer. The member who voted 3 had only thought about the basic percentage discount. After listing the rules, the team settled in the middle. | 5 |

All other stories were agreed within one round.

## Final estimates

| ID | Story (short) | Points |
|---|---|---|
| US-01 | Search products | 5 |
| US-02 | Filter by category and price | 3 |
| US-03 | Product details | 2 |
| US-04 | Favourites list | 2 |
| US-05 | Cart (reference story) | 3 |
| US-06 | Coupon code | 5 |
| US-07 | Pay for the order | 8 |
| US-08 | Order confirmation SMS and email | 3 |
| US-09 | Delivery time slot | 5 |
| US-10 | Order status tracking | 5 |
| US-11 | Delivery partner updates status | 5 |
| US-12 | Rate the delivery | 2 |
| | Total | 48 |
