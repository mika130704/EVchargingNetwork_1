package ev;

import java.util.List;

public final class ChargingPointManager {
    private final LocationManager locations;

    public ChargingPointManager(LocationManager locations) {
        this.locations = locations;
    }

    public void createChargingPoint(int locationId, int pointId, ChargingType type, ChargingStatus status) {
        locations.getLocation(locationId).addChargingPoint(new ChargingPoint(pointId, type, status));
    }

    public List<ChargingPoint> listChargingPoints(int locationId) {
        return locations.getLocation(locationId).getChargingPoints();
    }

    public ChargingPoint getChargingPoint(int locationId, int pointId) {
        return locations.getLocation(locationId).getChargingPoint(pointId);
    }

    public void updateStatus(int locationId, int pointId, ChargingStatus status) {
        getChargingPoint(locationId, pointId).updateStatus(status);
    }

    public void markOutOfOrder(int locationId, int pointId) {
        updateStatus(locationId, pointId, ChargingStatus.OUT_OF_ORDER);
    }

    public ChargingPoint selectAvailablePoint(int locationId, int pointId) {
        ChargingPoint point = getChargingPoint(locationId, pointId);
        if (!point.isAvailable()) {
            throw new IllegalArgumentException("Charging point is not available");
        }
        return point;
    }
}
