Feature: Manage prices

  @OWN-US-013
  Scenario: Select a location for price management - Central
    Given the reference network
    When the Owner reads the tariffs for location 1
    Then the AC and DC tariffs are "0.30, 0.05, 0.50, 0.10"

  @OWN-US-013
  Scenario: Select a location for price management - North
    Given the reference network
    When the Owner reads the tariffs for location 2
    Then the AC and DC tariffs are "0.35, 0.06, 0.55, 0.12"

  @OWN-US-014
  Scenario: Configure AC energy prices - valid price
    Given the reference network
    When the Owner saves the AC energy price "0.77" for location 1
    And the Owner reads the tariffs for location 1
    Then the AC and DC tariffs are "0.77, 0.05, 0.50, 0.10"

  @OWN-US-014
  Scenario: Configure AC energy prices - negative price
    Given the reference network
    When the Owner saves the AC energy price "-0.01" for location 1
    Then the request is rejected with "Prices must be non-negative"
    When the Owner reads the tariffs for location 1
    Then the AC and DC tariffs are "0.30, 0.05, 0.50, 0.10"

  @OWN-US-015
  Scenario: Configure DC energy prices - valid price
    Given the reference network
    When the Owner saves the DC energy price "0.77" for location 1
    And the Owner reads the tariffs for location 1
    Then the AC and DC tariffs are "0.30, 0.05, 0.77, 0.10"

  @OWN-US-015
  Scenario: Configure DC energy prices - negative price
    Given the reference network
    When the Owner saves the DC energy price "-0.01" for location 1
    Then the request is rejected with "Prices must be non-negative"
    When the Owner reads the tariffs for location 1
    Then the AC and DC tariffs are "0.30, 0.05, 0.50, 0.10"

  @OWN-US-016
  Scenario: Configure AC parking prices - valid price
    Given the reference network
    When the Owner saves the AC parking price "0.77" for location 1
    And the Owner reads the tariffs for location 1
    Then the AC and DC tariffs are "0.30, 0.77, 0.50, 0.10"

  @OWN-US-016
  Scenario: Configure AC parking prices - negative price
    Given the reference network
    When the Owner saves the AC parking price "-0.01" for location 1
    Then the request is rejected with "Prices must be non-negative"
    When the Owner reads the tariffs for location 1
    Then the AC and DC tariffs are "0.30, 0.05, 0.50, 0.10"

  @OWN-US-017
  Scenario: Configure DC parking prices - valid price
    Given the reference network
    When the Owner saves the DC parking price "0.77" for location 1
    And the Owner reads the tariffs for location 1
    Then the AC and DC tariffs are "0.30, 0.05, 0.50, 0.77"

  @OWN-US-017
  Scenario: Configure DC parking prices - negative price
    Given the reference network
    When the Owner saves the DC parking price "-0.01" for location 1
    Then the request is rejected with "Prices must be non-negative"
    When the Owner reads the tariffs for location 1
    Then the AC and DC tariffs are "0.30, 0.05, 0.50, 0.10"

  @OWN-US-018
  Scenario: Apply updated tariffs to a location - all points receive the matching tariff
    Given the reference network
    When the Owner saves tariffs "0.40, 0.08, 0.65, 0.15" for location 1
    Then point 101 at location 1 uses tariff "0.40, 0.08"
    And point 102 at location 1 uses tariff "0.65, 0.15"
    And point 103 at location 1 uses tariff "0.65, 0.15"
    And point 201 at location 2 uses tariff "0.35, 0.06"

  @OWN-US-018
  Scenario: Apply updated tariffs to a location - invalid update is atomic
    Given the reference network
    When the Owner saves tariffs "0.40, 0.08, 0.65, -0.15" for location 1
    Then the request is rejected with "Prices must be non-negative"
    And point 101 at location 1 uses tariff "0.30, 0.05"
    And point 102 at location 1 uses tariff "0.50, 0.10"
