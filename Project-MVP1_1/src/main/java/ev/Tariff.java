package ev;

import java.math.BigDecimal;

public record Tariff(BigDecimal pricePerKWh, BigDecimal pricePerMinute) {
    public Tariff {
        if (pricePerKWh.signum() < 0 || pricePerMinute.signum() < 0) {
            throw new IllegalArgumentException("Prices must be non-negative");
        }
    }
}
