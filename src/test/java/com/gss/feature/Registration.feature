Feature: User Registration

  Scenario: user registration with different data
    Given User is on registration page
    When user enters following user details
      | Jay       | Shankar | jayshankarprasad57@gmail.com | 7827299332 | New Delhi |
      | Naman     | Priya   | namanpriya21@gmail.com       | 7004850084 | Bangalore |
      | Tejaswini | Kumari  | tej2k10@gmail.com            | 7480811200 | Bihar     |
    Then User registration is successful