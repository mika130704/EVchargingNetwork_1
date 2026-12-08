package ev;

import java.math.BigDecimal;

public final class EVChargingNetworkMain {
    private EVChargingNetworkMain() {
    }

    public static void main(String[] args) {
        LocationManager locations = new LocationManager();
        ChargingPointManager points = new ChargingPointManager(locations);
        TariffManager tariffs = new TariffManager(locations);
        OwnerManager owners = new OwnerManager();
        CustomerManager customers = new CustomerManager();
        initializeNetwork(locations, points);

        owners.createOwner(new Owner(1, "Network Owner", "owner@example.test", "demo-owner"));
        Owner owner = owners.login("owner@example.test", "demo-owner");
        System.out.println("Owner signed in: " + owner.name());
        System.out.println("Network overview:");
        for (ChargingLocation station : locations.listLocations()) {
            System.out.printf("  %d %s, %s (%d points)%n", station.locationId(), station.name(),
                    station.address(), station.getChargingPoints().size());
        }

        ChargingLocation selected = locations.getLocation(2);
        int locationId = selected.locationId();
        System.out.println("Owner opens " + selected.name());
        showPoints(points, locationId);
        points.updateStatus(locationId, 203, ChargingStatus.AVAILABLE);
        points.markOutOfOrder(locationId, 202);
        showPoints(points, locationId);

        showTariffs(tariffs, locationId);
        tariffs.updateEnergyPrice(locationId, ChargingType.AC, new BigDecimal("0.32"));
        tariffs.updateEnergyPrice(locationId, ChargingType.DC, new BigDecimal("0.58"));
        tariffs.updateParkingPrice(locationId, ChargingType.AC, new BigDecimal("0.06"));
        tariffs.updateParkingPrice(locationId, ChargingType.DC, new BigDecimal("0.12"));
        tariffs.saveTariffs(locationId, tariff("0.34", "0.07"), tariff("0.59", "0.14"));
        System.out.println("Tariffs after saving:");
        showTariffs(tariffs, locationId);

        customers.register(1, "Ada", "ada@example.test", "demo-ada");
        customers.createCustomer(2, "Ben", "ben@example.test", "demo-ben", new BigDecimal("12.50"));
        customers.createCustomer(3, "Clara", "clara@example.test", "demo-clara", new BigDecimal("30.00"));
        customers.createCustomer(4, "David", "david@example.test", "demo-david", new BigDecimal("5.10"));
        customers.createCustomer(5, "Eva", "eva@example.test", "demo-eva", new BigDecimal("22.00"));
        System.out.println("Owner opens a customer account:");
        showAccount(customers.getCustomer(2));

        Customer customer = customers.login("ada@example.test", "demo-ada");
        System.out.println("Customer opens their own account:");
        showAccount(customers.accountOverview(customer));
        System.out.printf("Customer finds %d stations and opens %s.%n", locations.listLocations().size(), selected.name());
        showPoints(points, locationId);
        showTariffs(tariffs, locationId);
        ChargingPoint selection = points.selectAvailablePoint(locationId, 201);
        System.out.printf("Customer selects point %d (%s).%n", selection.pointId(), selection.type());
    }

    private static void initializeNetwork(LocationManager locations, ChargingPointManager points) {
        String[] stationNames = {"Innere Stadt", "Leopoldstadt", "Landstrasse", "Wieden", "Margareten",
                "Mariahilf", "Neubau", "Josefstadt", "Alsergrund", "Favoriten"};
        int[] pointCounts = {2, 3, 4, 5, 2, 3, 4, 5, 2, 3};
        ChargingStatus[] statuses = {ChargingStatus.AVAILABLE, ChargingStatus.OCCUPIED, ChargingStatus.OUT_OF_ORDER};
        for (int index = 0; index < stationNames.length; index++) {
            int id = index + 1;
            locations.createLocation(new ChargingLocation(id, stationNames[index], "Vienna " + (1000 + id * 10),
                    tariff("0.30", "0.05"), tariff("0.50", "0.10")));
            for (int number = 1; number <= pointCounts[index]; number++) {
                ChargingType type = number % 2 == 0 ? ChargingType.DC : ChargingType.AC;
                points.createChargingPoint(id, id * 100 + number, type, statuses[(number - 1) % statuses.length]);
            }
        }
    }

    private static Tariff tariff(String energy, String parking) {
        return new Tariff(new BigDecimal(energy), new BigDecimal(parking));
    }

    private static void showPoints(ChargingPointManager points, int locationId) {
        for (ChargingPoint point : points.listChargingPoints(locationId)) {
            System.out.printf("  Point %d, %s, %s%n", point.pointId(), point.type(), point.status());
        }
    }

    private static void showTariffs(TariffManager tariffs, int locationId) {
        for (ChargingType type : ChargingType.values()) {
            Tariff tariff = tariffs.getTariff(locationId, type);
            System.out.printf("  %s: EUR %s/kWh, EUR %s/min%n", type, tariff.pricePerKWh(), tariff.pricePerMinute());
        }
    }

    private static void showAccount(Customer customer) {
        System.out.printf("  %s (%s), prepaid balance EUR %s%n", customer.name(), customer.email(),
                customer.prepaidAccount().balance());
    }
}
