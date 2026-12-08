Feature: Monitor the network

  @OWN-US-002
  Scenario: Open the network overview - registered network
    Given the reference network
    When the Owner opens the network overview
    Then the location IDs are "1, 2"

  @OWN-US-002
  Scenario: Open the network overview - empty network
    Given a network with no registered data
    When the Owner opens the network overview
    Then no locations are displayed

  @OWN-US-003
  Scenario: View all charging locations - Group 1 network inventory
    Given a network with no registered data
    And these charging locations and points:
      | id | name | address | points |
      | 1 | Innere Stadt | Vienna 1010 | 101:AC:AVAILABLE, 102:DC:OCCUPIED |
      | 2 | Leopoldstadt | Vienna 1020 | 201:AC:AVAILABLE, 202:DC:OCCUPIED, 203:AC:OUT_OF_ORDER |
      | 3 | Landstrasse | Vienna 1030 | 301:AC:AVAILABLE, 302:DC:OCCUPIED, 303:AC:OUT_OF_ORDER, 304:DC:AVAILABLE |
      | 4 | Wieden | Vienna 1040 | 401:AC:AVAILABLE, 402:DC:OCCUPIED, 403:AC:OUT_OF_ORDER, 404:DC:AVAILABLE, 405:AC:OCCUPIED |
      | 5 | Margareten | Vienna 1050 | 501:AC:AVAILABLE, 502:DC:OCCUPIED |
      | 6 | Mariahilf | Vienna 1060 | 601:AC:AVAILABLE, 602:DC:OCCUPIED, 603:AC:OUT_OF_ORDER |
      | 7 | Neubau | Vienna 1070 | 701:AC:AVAILABLE, 702:DC:OCCUPIED, 703:AC:OUT_OF_ORDER, 704:DC:AVAILABLE |
      | 8 | Josefstadt | Vienna 1080 | 801:AC:AVAILABLE, 802:DC:OCCUPIED, 803:AC:OUT_OF_ORDER, 804:DC:AVAILABLE, 805:AC:OCCUPIED |
      | 9 | Alsergrund | Vienna 1090 | 901:AC:AVAILABLE, 902:DC:OCCUPIED |
      | 10 | Favoriten | Vienna 1100 | 1001:AC:AVAILABLE, 1002:DC:OCCUPIED, 1003:AC:OUT_OF_ORDER |
    When the Owner opens the charging location list
    Then all 10 locations have 2 to 5 charging points each

  @OWN-US-003
  Scenario: View all charging locations - empty list
    Given a network with no registered data
    When the Owner opens the charging location list
    Then no locations are displayed

  @OWN-US-004
  Scenario: Select a charging location - known location
    Given the reference network
    When the Owner opens location 1
    Then the location is "Central" at "Ring 1"
    And the location has point IDs "101, 102, 103"

  @OWN-US-004
  Scenario: Select a charging location - unknown location
    Given the reference network
    When the Owner opens location 99
    Then the request is rejected with "Unknown location: 99"

  @OWN-US-005
  Scenario: View current statuses - Central
    Given the reference network
    When the Owner opens the charging point overview for location 1
    Then the point statuses are "101=AVAILABLE, 102=OCCUPIED, 103=OUT_OF_ORDER"

  @OWN-US-005
  Scenario: View current statuses - North
    Given the reference network
    When the Owner opens the charging point overview for location 2
    Then the point statuses are "201=AVAILABLE, 202=AVAILABLE"
