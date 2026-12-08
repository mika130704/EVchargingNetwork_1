Feature: Manage charging locations

  @OWN-US-006
  Scenario: View location information - known location
    Given the reference network
    When the Owner opens location 1
    Then the location is "Central" at "Ring 1"
    And the location has point IDs "101, 102, 103"

  @OWN-US-006
  Scenario: View location information - unknown location
    Given the reference network
    When the Owner opens location 99
    Then the request is rejected with "Unknown location: 99"
