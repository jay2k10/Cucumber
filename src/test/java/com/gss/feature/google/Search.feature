Feature: Search google home page,Only open the google search home page

  Scenario: open the google home page

    Given navigate to the google home page
    When enter "jay shankar" in search field
    Then quit the browser