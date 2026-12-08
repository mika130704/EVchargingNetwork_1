# EV Charging Network MVP Part 1 — Group 1

Open this folder or its `pom.xml` as a Maven project in IntelliJ IDEA. Use JDK 17 or newer. Run `ev.EVChargingNetworkMain` for the console demonstration, or run `mvn test` for the Cucumber acceptance tests. The standalone demo can also be started after compilation with `java -cp target/classes ev.EVChargingNetworkMain`.

## Stories covered

| Epic | User stories |
| --- | --- |
| E-01 Owner access | OWN-US-001 |
| E-02 Network monitoring | OWN-US-002 to OWN-US-005 |
| E-03 Charging locations | OWN-US-006 |
| E-04 Charging points | OWN-US-009 to OWN-US-012 |
| E-05 Prices | OWN-US-013 to OWN-US-018 |
| E-06 Customer accounts | OWN-US-019 and OWN-US-020 |
| E-07 Register and access account | CUS-US-001 to CUS-US-003 |
| E-08 Prepaid account | CUS-US-004 |
| E-09 Find a charging station | CUS-US-008 to CUS-US-013 |
| E-10 Select a charging point | CUS-US-014 |

Find the feature files under `src/test/resources/features` and the Java step definitions in `src/test/java/ev/NetworkSteps.java`. Every scenario is tagged with its original story ID. The inventory scenario in E-02 includes ten locations and their 33 charging points, and the customer examples in E-06 to E-08 each include five customer accounts.

## Part 1 assumptions

- A station in the assignment corresponds to `ChargingLocation` in the Group 1 UML model. Each point belongs to one location, and its ID is unique within that location.
- The example data use 2–5 points per station. The application allows different inventory sizes.
- Prices and prepaid balances are in euros and use `BigDecimal`. A new customer starts with zero credit. A point uses the current location tariff for its type. Selection checks availability without reserving the point.
- Data are kept in memory. Role names in the station and tariff scenarios identify the actors. The console demonstrates login and customer account access, with manager classes exposed as in-process business services.
- OWN-US-007 and OWN-US-008 are backlog items. Top-ups, transaction history, sufficient-credit checks for a session, charging sessions and billing are deferred.

## Verification

The full acceptance suite passed 59 scenarios (209 steps). For a targeted red/green check of CUS-US-014, removing the availability guard caused the occupied-point and out-of-order scenarios to fail. With the guard in place, all three selection scenarios passed. The main class was also run directly.
