Feature: View customer accounts

  Background:
    Given these customers:
      | id | name | email | password | balance |
      | 1 | Ada | ada@example.test | demo-ada | 0.00 |
      | 2 | Ben | ben@example.test | demo-ben | 12.50 |
      | 3 | Clara | clara@example.test | demo-clara | 30.00 |
      | 4 | David | david@example.test | demo-david | 5.10 |
      | 5 | Eva | eva@example.test | demo-eva | 22.00 |

  @OWN-US-019
  Scenario: Select a customer account - registered customer
    When the Owner opens customer 5
    Then the account belongs to 5 "Eva" with email "eva@example.test"

  @OWN-US-019
  Scenario: Select a customer account - unknown customer
    When the Owner opens customer 99
    Then the request is rejected with "Unknown customer: 99"

  @OWN-US-020
  Scenario: View a customer balance - existing credit
    When the Owner opens customer 2
    Then the account balance is "12.50"

  @OWN-US-020
  Scenario: View a customer balance - zero credit
    When the Owner opens customer 1
    Then the account balance is "0.00"
