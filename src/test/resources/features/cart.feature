Feature: Shopping cart
  As a customer
  I want to add and remove items in my cart
  So that I can see what I will pay, including shipping

  Background:
    Given an empty cart

  Rule: Items can be added and removed within the quantity limits

    @smoke
    Scenario: Add one item
      When I add 1 "Pen" to the cart
      Then the cart contains 1 "Pen"

    @regression
    Scenario: Add the same item twice
      When I add 2 "Pen" to the cart
      And I add 3 "Pen" to the cart
      Then the cart contains 5 "Pen"

    @regression
    Scenario: Remove an item
      Given the cart has 1 "Notebook"
      When I remove "Notebook" from the cart
      Then the cart is empty

    @regression
    Scenario: Customer adds several items at once
      When the customer adds these items
        | item     | quantity |
        | Pen      | 2        |
        | Notebook | 1        |
        | Backpack | 1        |
      Then the cart contains 2 "Pen"
      And the subtotal should be $49

    @negative
    Scenario: Quantity zero is refused
      When I add 0 "Pen" to the cart
      Then the request is refused with message "Quantity must be at least 1"
      But the cart is empty

    @negative
    Scenario: Eleventh unit is refused
      Given the cart has 10 "Pen"
      When I add 1 "Pen" to the cart
      Then the request is refused with message "Maximum 10 of any one item"
      But the cart contains 10 "Pen"

    @negative
    Scenario: Removed item does not appear in the cart
      Given the cart has 1 "Notebook"
      And the cart has 2 "Pen"
      When I remove "Notebook" from the cart
      Then the cart does not contain "Notebook"
      But the cart contains 2 "Pen"

  Rule: Totals and shipping are calculated from the cart contents

    @smoke
    Scenario: Empty cart total is zero
      Then the subtotal should be $0
      And the total should be $0

    @regression
    Scenario: Subtotal of mixed items
      When I add 3 "Pen" to the cart
      And I add 2 "Notebook" to the cart
      Then the subtotal should be $16

    @smoke
    Scenario: Shipping is charged below fifty dollars
      Given the cart has 1 "Backpack"
      Then the shipping should be $5
      And the total should be $45

    @regression
    Scenario: Shipping is free at fifty dollars
      Given the cart has 1 "Backpack"
      And the cart has 2 "Notebook"
      Then the shipping should be $0
      And the total should be $50

  Rule: Discount codes reduce the subtotal

    @regression
    Scenario Outline: Discount codes and the fifty dollar shipping boundary
      Given the cart has <backpacks> "Backpack"
      And the cart has <notebooks> "Notebook"
      And the cart has <pens> "Pen"
      When the customer applies the code "<code>"
      Then the discounted subtotal should be <discounted>
      And the shipping should be <shipping>
      And the total should be <total>

      Examples:
        | backpacks | notebooks | pens | code    | discounted | shipping | total  |
        | 1         | 1         | 1    | SAVE10  | $42.30     | $5       | $47.30 |
        | 2         | 3         | 2    | SAVE20  | $99        | $0       | $99    |
        | 2         | 2         | 5    | SAVE20  | $80        | $0       | $80    |
        | 1         | 2         | 3    | SAVE10  | $50.40     | $0       | $50.40 |
        | 1         | 1         | 5    | SAVE10  | $49.50     | $5       | $54.50 |
        | 1         | 1         | 1    | INVALID | $47        | $5       | $52    |

    @negative
    Scenario: Invalid discount code is refused
      Given the cart has 1 "Backpack"
      When the customer applies the code "BADCODE"
      Then the request is refused with message "Invalid code"