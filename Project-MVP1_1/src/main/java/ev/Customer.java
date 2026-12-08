package ev;

public final class Customer extends User {
    private final PrepaidAccount prepaidAccount;

    Customer(int id, String name, String email, String password, PrepaidAccount prepaidAccount) {
        super(id, name, email, password);
        this.prepaidAccount = prepaidAccount;
    }

    public PrepaidAccount prepaidAccount() {
        return prepaidAccount;
    }
}
