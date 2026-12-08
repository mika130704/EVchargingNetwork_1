package ev;

import java.math.BigDecimal;

public final class TariffManager {
    private final LocationManager locations;

    public TariffManager(LocationManager locations) {
        this.locations = locations;
    }

    public Tariff getTariff(int locationId, ChargingType type) {
        return locations.getLocation(locationId).tariff(type);
    }

    public Tariff getPointTariff(int locationId, int pointId) {
        ChargingLocation location = locations.getLocation(locationId);
        return location.tariff(location.getChargingPoint(pointId).type());
    }

    public void saveTariffs(int locationId, Tariff ac, Tariff dc) {
        locations.getLocation(locationId).saveTariffs(ac, dc);
    }

    public void updateEnergyPrice(int locationId, ChargingType type, BigDecimal price) {
        Tariff old = getTariff(locationId, type);
        updateTariff(locationId, type, new Tariff(price, old.pricePerMinute()));
    }

    public void updateParkingPrice(int locationId, ChargingType type, BigDecimal price) {
        Tariff old = getTariff(locationId, type);
        updateTariff(locationId, type, new Tariff(old.pricePerKWh(), price));
    }

    private void updateTariff(int locationId, ChargingType type, Tariff tariff) {
        ChargingLocation location = locations.getLocation(locationId);
        switch (type) {
            case AC -> location.saveTariffs(tariff, location.tariff(ChargingType.DC));
            case DC -> location.saveTariffs(location.tariff(ChargingType.AC), tariff);
        }
    }
}
