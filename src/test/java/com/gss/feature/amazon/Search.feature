Feature: Amazon Search

  Scenario: Search a product
    Given I have a search field on Amazon page
    When I search with a product name "Apple macbook pro" and price 1000
    Then Product with name "Apple macbook pro" should be displayed