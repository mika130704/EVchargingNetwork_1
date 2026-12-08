Feature: Access the system as an Owner

  @OWN-US-001
  Scenario: Log in as an Owner - correct credentials
    Given the reference owner
    When the Owner logs in with email "owner@example.test" and password "demo-owner"
    Then the logged-in user ID is 1

  @OWN-US-001
  Scenario: Log in as an Owner - incorrect credentials
    Given the reference owner
    When the Owner logs in with email "owner@example.test" and password "wrong"
    Then the request is rejected with "Invalid credentials"
