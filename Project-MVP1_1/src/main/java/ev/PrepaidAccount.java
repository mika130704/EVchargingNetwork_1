package ev;

import java.math.BigDecimal;

public record PrepaidAccount(int accountId, BigDecimal balance) {
    public PrepaidAccount {
        if (balance.signum() < 0) {
            throw new IllegalArgumentException("Balance must be non-negative");
        }
    }
}
