package ev;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class ChargingLocation {
    private final int locationId;
    private final String name;
    private final String address;
    private final Map<Integer, ChargingPoint> points = new LinkedHashMap<>();
    private Map<ChargingType, Tariff> tariffs;

    public ChargingLocation(int locationId, String name, String address, Tariff ac, Tariff dc) {
        this.locationId = locationId;
        this.name = Objects.requireNonNull(name);
        this.address = Objects.requireNonNull(address);
        saveTariffs(ac, dc);
    }

    public int locationId() {
        return locationId;
    }

    public String name() {
        return name;
    }

    public String address() {
        return address;
    }

    public List<ChargingPoint> getChargingPoints() {
        return List.copyOf(points.values());
    }

    void addChargingPoint(ChargingPoint point) {
        if (points.putIfAbsent(point.pointId(), point) != null) {
            throw new IllegalArgumentException("Duplicate point: " + point.pointId());
        }
    }

    ChargingPoint getChargingPoint(int pointId) {
        ChargingPoint point = points.get(pointId);
        if (point == null) {
            throw new IllegalArgumentException("Unknown point: " + pointId);
        }
        return point;
    }

    public Tariff tariff(ChargingType type) {
        return tariffs.get(type);
    }

    void saveTariffs(Tariff ac, Tariff dc) {
        tariffs = Map.of(ChargingType.AC, ac, ChargingType.DC, dc);
    }
}
