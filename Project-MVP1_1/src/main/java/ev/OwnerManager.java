package ev;

import java.util.HashMap;
import java.util.Map;

public final class OwnerManager {
    private final Map<String, Owner> owners = new HashMap<>();

    public void createOwner(Owner owner) {
        if (owners.putIfAbsent(owner.email(), owner) != null) {
            throw new IllegalArgumentException("Email already registered");
        }
    }

    public Owner login(String email, String password) {
        Owner owner = owners.get(User.normalizeEmail(email));
        if (owner == null || !owner.matchesPassword(password)) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        return owner;
    }
}
