Feature: Find a charging station

  @CUS-US-008
  Scenario: Open station overview - registered locations
    Given the reference network
    When the Customer opens the network overview
    Then the location IDs are "1, 2"

  @CUS-US-008
  Scenario: Open station overview - empty network
    Given a network with no registered data
    When the Customer opens the network overview
    Then no locations are displayed

  @CUS-US-009
  Scenario: View available charging locations - registered locations
    Given the reference network
    When the Customer opens the charging location list
    Then the location IDs are "1, 2"

  @CUS-US-009
  Scenario: View available charging locations - empty network
    Given a network with no registered data
    When the Customer opens the charging location list
    Then no locations are displayed

  @CUS-US-010
  Scenario: Select a charging location - known location
    Given the reference network
    When the Customer opens location 1
    Then the location is "Central" at "Ring 1"
    And the location has point IDs "101, 102, 103"

  @CUS-US-010
  Scenario: Select a charging location - unknown location
    Given the reference network
    When the Customer opens location 99
    Then the request is rejected with "Unknown location: 99"

  @CUS-US-011
  Scenario: View point statuses - Central
    Given the reference network
    When the Customer opens the charging point overview for location 1
    Then the point statuses are "101=AVAILABLE, 102=OCCUPIED, 103=OUT_OF_ORDER"

  @CUS-US-011
  Scenario: View point statuses - North
    Given the reference network
    When the Customer opens the charging point overview for location 2
    Then the point statuses are "201=AVAILABLE, 202=AVAILABLE"

  @CUS-US-012
  Scenario: View point charging types - Central
    Given the reference network
    When the Customer opens the charging point overview for location 1
    Then the point types are "101=AC, 102=DC, 103=DC"

  @CUS-US-012
  Scenario: View point charging types - North
    Given the reference network
    When the Customer opens the charging point overview for location 2
    Then the point types are "201=AC, 202=AC"

  @CUS-US-013
  Scenario: View current charging and parking prices - Central
    Given the reference network
    When the Customer reads the tariffs for location 1
    Then the AC and DC tariffs are "0.30, 0.05, 0.50, 0.10"

  @CUS-US-013
  Scenario: View current charging and parking prices - North
    Given the reference network
    When the Customer reads the tariffs for location 2
    Then the AC and DC tariffs are "0.35, 0.06, 0.55, 0.12"
