package ev;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static org.junit.Assert.*;

public class NetworkSteps {
    private LocationManager locations = new LocationManager();
    private ChargingPointManager points = new ChargingPointManager(locations);
    private TariffManager tariffs = new TariffManager(locations);
    private final CustomerManager customers = new CustomerManager();
    private final OwnerManager owners = new OwnerManager();

    private List<ChargingLocation> locationList;
    private ChargingLocation location;
    private List<ChargingPoint> pointList;
    private ChargingPoint selectedPoint;
    private List<Tariff> locationTariffs;
    private Customer customer;
    private Customer signedInCustomer;
    private User signedInUser;
    private IllegalArgumentException rejection;

    @Given("a network with no registered data")
    public void emptyNetwork() {
        locations = new LocationManager();
        points = new ChargingPointManager(locations);
        tariffs = new TariffManager(locations);
    }

    @Given("the reference network")
    public void referenceNetwork() {
        addLocation(1, "Central", "Ring 1", "0.30, 0.05", "0.50, 0.10",
                "101:AC:AVAILABLE, 102:DC:OCCUPIED, 103:DC:OUT_OF_ORDER");
        addLocation(2, "North", "Nordbahn 2", "0.35, 0.06", "0.55, 0.12",
                "201:AC:AVAILABLE, 202:AC:AVAILABLE");
    }

    @Given("these charging locations and points:")
    public void chargingLocations(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            addLocation(Integer.parseInt(row.get("id")), row.get("name"), row.get("address"),
                    "0.30, 0.05", "0.50, 0.10", row.get("points"));
        }
    }

    private void addLocation(int id, String name, String address, String ac, String dc, String pointData) {
        locations.createLocation(new ChargingLocation(id, name, address, parseTariff(ac), parseTariff(dc)));
        for (String entry : pointData.split(", ")) {
            String[] fields = entry.split(":");
            points.createChargingPoint(id, Integer.parseInt(fields[0]),
                    ChargingType.valueOf(fields[1]), ChargingStatus.valueOf(fields[2]));
        }
    }

    @Given("these customers:")
    public void referenceCustomers(DataTable table) {
        for (Map<String, String> row : table.asMaps()) {
            customers.createCustomer(Integer.parseInt(row.get("id")), row.get("name"),
                    row.get("email"), row.get("password"), new BigDecimal(row.get("balance")));
        }
    }

    @Given("the reference owner")
    public void referenceOwner() {
        owners.createOwner(new Owner(1, "Network Owner", "owner@example.test", "demo-owner"));
    }

    @Given("customer {string} is signed in with password {string}")
    public void signInCustomer(String email, String password) {
        signedInCustomer = customers.login(email, password);
    }

    @When("^the (?:Owner|Customer) opens the (?:network overview|charging location list)$")
    public void listLocations() {
        locationList = locations.listLocations();
    }

    @When("^the (?:Owner|Customer) opens location (\\d+)$")
    public void openLocation(int id) {
        location = attempt(() -> locations.getLocation(id));
    }

    @When("^the (?:Owner|Customer) opens the charging point overview for location (\\d+)$")
    public void pointOverview(int id) {
        pointList = points.listChargingPoints(id);
    }

    @When("the Owner sets point {int} at location {int} to {string}")
    public void updateStatus(int pointId, int locationId, String status) {
        attempt(() -> {
            points.updateStatus(locationId, pointId, ChargingStatus.valueOf(status));
            return null;
        });
    }

    @When("the Owner marks point {int} at location {int} out of order")
    public void outOfOrder(int pointId, int locationId) {
        points.markOutOfOrder(locationId, pointId);
    }

    @When("^the (?:Owner|Customer) reads the tariffs for location (\\d+)$")
    public void openTariffs(int id) {
        locationTariffs = List.of(tariffs.getTariff(id, ChargingType.AC), tariffs.getTariff(id, ChargingType.DC));
    }

    @When("the Owner saves the {word} energy price {string} for location {int}")
    public void updateEnergyPrice(String type, String amount, int id) {
        attempt(() -> {
            tariffs.updateEnergyPrice(id, ChargingType.valueOf(type), new BigDecimal(amount));
            return null;
        });
    }

    @When("the Owner saves the {word} parking price {string} for location {int}")
    public void updateParkingPrice(String type, String amount, int id) {
        attempt(() -> {
            tariffs.updateParkingPrice(id, ChargingType.valueOf(type), new BigDecimal(amount));
            return null;
        });
    }

    @When("the Owner saves tariffs {string} for location {int}")
    public void saveTariffs(String csv, int id) {
        String[] prices = csv.split(", ");
        attempt(() -> {
            tariffs.saveTariffs(id, new Tariff(new BigDecimal(prices[0]), new BigDecimal(prices[1])),
                    new Tariff(new BigDecimal(prices[2]), new BigDecimal(prices[3])));
            return null;
        });
    }

    @When("the Owner opens customer {int}")
    public void openCustomer(int id) {
        customer = attempt(() -> customers.getCustomer(id));
    }

    @When("a customer registers as {int} {string} with email {string} and password {string}")
    public void register(int id, String name, String email, String password) {
        customer = attempt(() -> customers.register(id, name, email, password));
    }

    @When("the Owner logs in with email {string} and password {string}")
    public void loginOwner(String email, String password) {
        signedInUser = attempt(() -> owners.login(email, password));
    }

    @When("the Customer logs in with email {string} and password {string}")
    public void loginCustomer(String email, String password) {
        signedInCustomer = attempt(() -> customers.login(email, password));
        signedInUser = signedInCustomer;
    }

    @When("the Customer opens their account overview")
    public void ownAccount() {
        customer = attempt(() -> customers.accountOverview(signedInCustomer));
    }

    @When("the Customer selects point {int} at location {int}")
    public void selectPoint(int pointId, int locationId) {
        selectedPoint = attempt(() -> points.selectAvailablePoint(locationId, pointId));
    }

    @Then("the location IDs are {string}")
    public void locationIds(String ids) {
        assertEquals(idList(ids), locationList.stream().map(ChargingLocation::locationId).toList());
    }

    @Then("no locations are displayed")
    public void noLocations() {
        assertEquals(List.of(), locationList);
    }

    @Then("all {int} locations have {int} to {int} charging points each")
    public void checkInventory(int count, int min, int max) {
        assertEquals(count, locationList.size());
        for (ChargingLocation entry : locationList) {
            int pointCount = entry.getChargingPoints().size();
            assertTrue(entry.name() + " has " + pointCount + " points", pointCount >= min && pointCount <= max);
        }
    }

    @Then("the location is {string} at {string}")
    public void checkLocation(String name, String address) {
        assertNotNull(location);
        assertEquals(name, location.name());
        assertEquals(address, location.address());
    }

    @Then("the location has point IDs {string}")
    public void checkLocationPoints(String ids) {
        assertEquals(idList(ids), location.getChargingPoints().stream().map(ChargingPoint::pointId).toList());
    }

    @Then("the point IDs are {string}")
    public void checkPointIds(String ids) {
        assertEquals(idList(ids), pointList.stream().map(ChargingPoint::pointId).toList());
    }

    @Then("the point statuses are {string}")
    public void checkStatuses(String statuses) {
        assertEquals(List.of(statuses.split(", ")),
                pointList.stream().map(point -> point.pointId() + "=" + point.status()).toList());
    }

    @Then("the point types are {string}")
    public void checkTypes(String types) {
        assertEquals(List.of(types.split(", ")),
                pointList.stream().map(point -> point.pointId() + "=" + point.type()).toList());
    }

    @Then("point {int} at location {int} has status {string}")
    public void checkStatus(int pointId, int locationId, String status) {
        assertEquals(ChargingStatus.valueOf(status), points.getChargingPoint(locationId, pointId).status());
    }

    @Then("the AC and DC tariffs are {string}")
    public void checkTariffs(String csv) {
        List<String> actual = new ArrayList<>();
        for (Tariff tariff : locationTariffs) {
            actual.add(tariff.pricePerKWh().toPlainString());
            actual.add(tariff.pricePerMinute().toPlainString());
        }
        assertEquals(List.of(csv.split(", ")), actual);
    }

    @Then("point {int} at location {int} uses tariff {string}")
    public void checkPointTariff(int pointId, int locationId, String csv) {
        assertEquals(parseTariff(csv), tariffs.getPointTariff(locationId, pointId));
    }

    @Then("the account belongs to {int} {string} with email {string}")
    public void checkCustomer(int id, String name, String email) {
        assertNotNull(customer);
        assertEquals(id, customer.userId());
        assertEquals(name, customer.name());
        assertEquals(email, customer.email());
    }

    @Then("the account balance is {string}")
    public void checkBalance(String balance) {
        assertEquals(0, new BigDecimal(balance).compareTo(customer.prepaidAccount().balance()));
    }

    @Then("the logged-in user ID is {int}")
    public void checkUser(int id) {
        assertNotNull(signedInUser);
        assertEquals(id, signedInUser.userId());
    }

    @Then("point {int} is selected")
    public void checkSelectedPoint(int id) {
        assertNotNull(selectedPoint);
        assertEquals(id, selectedPoint.pointId());
    }

    @Then("the request is rejected with {string}")
    public void checkRejection(String message) {
        assertNotNull("Expected the request to be rejected", rejection);
        assertEquals(message, rejection.getMessage());
        rejection = null;
    }

    @After
    public void verifyNoUnexpectedRejection() {
        assertNull("Unexpected rejection", rejection);
    }

    private <T> T attempt(Supplier<T> request) {
        try {
            return request.get();
        } catch (IllegalArgumentException error) {
            rejection = error;
            return null;
        }
    }

    private static List<Integer> idList(String ids) {
        return List.of(ids.split(", ")).stream().map(Integer::parseInt).toList();
    }

    private static Tariff parseTariff(String csv) {
        String[] prices = csv.split(", ");
        return new Tariff(new BigDecimal(prices[0]), new BigDecimal(prices[1]));
    }
}
