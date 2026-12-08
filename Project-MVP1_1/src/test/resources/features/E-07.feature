Feature: Register and access an account

  Background:
    Given these customers:
      | id | name | email | password | balance |
      | 1 | Ada | ada@example.test | demo-ada | 0.00 |
      | 2 | Ben | ben@example.test | demo-ben | 12.50 |
      | 3 | Clara | clara@example.test | demo-clara | 30.00 |
      | 4 | David | david@example.test | demo-david | 5.10 |
      | 5 | Eva | eva@example.test | demo-eva | 22.00 |

  @CUS-US-001
  Scenario: Register an account - new customer
    When a customer registers as 6 "Lena" with email "lena@example.test" and password "demo-lena"
    Then the account belongs to 6 "Lena" with email "lena@example.test"
    And the account balance is "0.00"

  @CUS-US-001
  Scenario: Register an account - duplicate email
    When a customer registers as 6 "Someone Else" with email "EVA@example.test" and password "demo-other"
    Then the request is rejected with "Email already registered"
    When the Owner opens customer 5
    Then the account belongs to 5 "Eva" with email "eva@example.test"

  @CUS-US-002
  Scenario: Log in as a customer - correct credentials
    When the Customer logs in with email "eva@example.test" and password "demo-eva"
    Then the logged-in user ID is 5

  @CUS-US-002
  Scenario: Log in as a customer - incorrect password
    When the Customer logs in with email "eva@example.test" and password "wrong"
    Then the request is rejected with "Invalid credentials"

  @CUS-US-003
  Scenario: Open the account overview - signed-in customer
    Given customer "eva@example.test" is signed in with password "demo-eva"
    When the Customer opens their account overview
    Then the account belongs to 5 "Eva" with email "eva@example.test"

  @CUS-US-003
  Scenario: Open the account overview - anonymous request
    When the Customer opens their account overview
    Then the request is rejected with "Customer login required"
