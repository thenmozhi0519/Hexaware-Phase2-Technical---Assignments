# Task 4 - Acceptance Criteria (Given / When / Then)

Five stories are covered. Every story has at least one negative scenario.

## US-01 Search for a product

Scenario 1: Product found
- Given I am on the home screen
- When I type "milk" in the search box and tap Search
- Then I see a list of products with "milk" in the name, showing photo, price and weight, within 2 seconds

Scenario 2 (negative): Product not found
- Given I am on the home screen
- When I search for "xyzabc"
- Then I see the message "No products found" and a list of popular categories

## US-05 Cart

Scenario 1: Add an item
- Given I am viewing a product that is in stock
- When I tap "Add to cart"
- Then the item appears in my cart with quantity 1 and the cart total is updated

Scenario 2: Remove an item
- Given my cart has two different items
- When I remove one item
- Then the cart shows only the remaining item and the total reduces by the price of the removed item

Scenario 3 (negative): Quantity above stock
- Given a product has only 3 units in stock
- When I try to set the quantity to 5
- Then I see the message "Only 3 available" and the quantity stays at 3

## US-06 Apply a coupon code

Scenario 1: Valid coupon
- Given my cart total is Rs. 800 and coupon SAVE10 gives 10% off on orders above Rs. 500
- When I apply SAVE10
- Then a discount of Rs. 80 is shown and my total becomes Rs. 720

Scenario 2 (negative): Expired coupon
- Given coupon OLD20 expired yesterday
- When I apply OLD20
- Then I see "This coupon has expired" and my total does not change

Scenario 3 (negative): Cart below minimum value
- Given my cart total is Rs. 300 and SAVE10 needs a minimum of Rs. 500
- When I apply SAVE10
- Then I see "Add items worth Rs. 200 more to use this coupon" and no discount is applied

## US-07 Pay for the order

Scenario 1: Successful UPI payment
- Given my cart total is Rs. 720 and I selected UPI
- When I complete the payment in my UPI app
- Then my order is placed and I see the status "Order placed"

Scenario 2 (negative): Payment failure
- Given I selected card payment
- When the bank declines the payment
- Then I see "Payment failed. Please try again or choose another method", the order is not placed and my cart items are kept

Scenario 3: Cash on delivery
- Given cash on delivery is available for my pincode
- When I choose cash on delivery and place the order
- Then my order is placed with the label "Pay on delivery"

## US-10 Track the order status

Scenario 1: Status changes
- Given my order is placed
- When the store packs the order
- Then the status on my order screen changes to "Packed"

Scenario 2: Out for delivery
- Given the status is "Out for delivery"
- When I open the order screen
- Then I see the delivery partner's name and the expected arrival time

Scenario 3 (negative): Delayed delivery
- Given my delivery slot is 6 PM to 8 PM and the order has not arrived
- When the slot ends
- Then I get a notification "Your order is delayed" with a new expected time
