package ev;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LocationManager {
    private final Map<Integer, ChargingLocation> locations = new LinkedHashMap<>();

    public void createLocation(ChargingLocation location) {
        int id = location.locationId();
        if (locations.putIfAbsent(id, location) != null) {
            throw new IllegalArgumentException("Duplicate location: " + id);
        }
    }

    public List<ChargingLocation> listLocations() {
        return List.copyOf(locations.values());
    }

    public ChargingLocation getLocation(int id) {
        ChargingLocation location = locations.get(id);
        if (location == null) {
            throw new IllegalArgumentException("Unknown location: " + id);
        }
        return location;
    }
}
