Feature: Manage charging points

  @OWN-US-009
  Scenario: View points at a location - Central
    Given the reference network
    When the Owner opens the charging point overview for location 1
    Then the point IDs are "101, 102, 103"

  @OWN-US-009
  Scenario: View points at a location - North
    Given the reference network
    When the Owner opens the charging point overview for location 2
    Then the point IDs are "201, 202"

  @OWN-US-010
  Scenario: View point types - Central
    Given the reference network
    When the Owner opens the charging point overview for location 1
    Then the point types are "101=AC, 102=DC, 103=DC"

  @OWN-US-010
  Scenario: View point types - North
    Given the reference network
    When the Owner opens the charging point overview for location 2
    Then the point types are "201=AC, 202=AC"

  @OWN-US-011
  Scenario: Update the status of a point - save a new status
    Given the reference network
    When the Owner sets point 101 at location 1 to "OCCUPIED"
    Then point 101 at location 1 has status "OCCUPIED"
    And point 102 at location 1 has status "OCCUPIED"
    And point 201 at location 2 has status "AVAILABLE"

  @OWN-US-011
  Scenario: Update the status of a point - point at a different location
    Given the reference network
    When the Owner sets point 201 at location 1 to "OCCUPIED"
    Then the request is rejected with "Unknown point: 201"
    And point 201 at location 2 has status "AVAILABLE"

  @OWN-US-012
  Scenario: Mark a point as out of order - report a fault
    Given the reference network
    When the Owner marks point 101 at location 1 out of order
    Then point 101 at location 1 has status "OUT_OF_ORDER"
    And point 102 at location 1 has status "OCCUPIED"

  @OWN-US-012
  Scenario: Mark a point as out of order - repeat the update
    Given the reference network
    When the Owner marks point 103 at location 1 out of order
    Then point 103 at location 1 has status "OUT_OF_ORDER"
