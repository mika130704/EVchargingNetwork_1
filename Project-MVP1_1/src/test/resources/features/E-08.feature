Feature: View prepaid credit

  Background:
    Given these customers:
      | id | name | email | password | balance |
      | 1 | Ada | ada@example.test | demo-ada | 0.00 |
      | 2 | Ben | ben@example.test | demo-ben | 12.50 |
      | 3 | Clara | clara@example.test | demo-clara | 30.00 |
      | 4 | David | david@example.test | demo-david | 5.10 |
      | 5 | Eva | eva@example.test | demo-eva | 22.00 |

  @CUS-US-004
  Scenario: View available prepaid credit - positive credit
    Given customer "ben@example.test" is signed in with password "demo-ben"
    When the Customer opens their account overview
    Then the account balance is "12.50"

  @CUS-US-004
  Scenario: View available prepaid credit - zero credit
    Given customer "ada@example.test" is signed in with password "demo-ada"
    When the Customer opens their account overview
    Then the account balance is "0.00"
