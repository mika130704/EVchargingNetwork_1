package ev;

import java.util.Objects;

public final class ChargingPoint {
    private final int pointId;
    private final ChargingType type;
    private ChargingStatus status;

    public ChargingPoint(int pointId, ChargingType type, ChargingStatus status) {
        this.pointId = pointId;
        this.type = Objects.requireNonNull(type);
        updateStatus(status);
    }

    public int pointId() {
        return pointId;
    }

    public ChargingType type() {
        return type;
    }

    public ChargingStatus status() {
        return status;
    }

    void updateStatus(ChargingStatus status) {
        this.status = Objects.requireNonNull(status);
    }

    public boolean isAvailable() {
        return status == ChargingStatus.AVAILABLE;
    }
}
