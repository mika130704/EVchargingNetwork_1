Feature: Select an available charging point

  @CUS-US-014
  Scenario: Select an available charging point - available point
    Given the reference network
    When the Customer selects point 101 at location 1
    Then point 101 is selected
    And point 101 at location 1 has status "AVAILABLE"

  @CUS-US-014
  Scenario: Select an available charging point - occupied point
    Given the reference network
    When the Customer selects point 102 at location 1
    Then the request is rejected with "Charging point is not available"

  @CUS-US-014
  Scenario: Select an available charging point - out-of-order point
    Given the reference network
    When the Customer selects point 103 at location 1
    Then the request is rejected with "Charging point is not available"
