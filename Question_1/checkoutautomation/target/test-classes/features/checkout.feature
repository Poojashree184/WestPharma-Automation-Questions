Feature: Product Checkout

  Scenario: Checkout a product till payment page
    Given I launch the application
    When I search and select a product
    And I add the product to cart
    And I proceed to checkout
    Then I should reach the payment page