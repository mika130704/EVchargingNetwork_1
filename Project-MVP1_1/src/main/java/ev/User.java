package ev;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Locale;

public abstract class User {
    private static final SecureRandom RANDOM = new SecureRandom();

    private final int userId;
    private final String name;
    private final String email;
    private final byte[] salt = new byte[16];
    private final byte[] passwordHash;

    protected User(int userId, String name, String email, String password) {
        if (name.isBlank() || !normalizeEmail(email).matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+") || password.isBlank()) {
            throw new IllegalArgumentException("Name, valid email and password are required");
        }
        this.userId = userId;
        this.name = name.strip();
        this.email = normalizeEmail(email);
        RANDOM.nextBytes(salt);
        passwordHash = hash(password);
    }

    public int userId() {
        return userId;
    }

    public String name() {
        return name;
    }

    public String email() {
        return email;
    }

    static String normalizeEmail(String email) {
        return email.strip().toLowerCase(Locale.ROOT);
    }

    boolean matchesPassword(String password) {
        return MessageDigest.isEqual(passwordHash, hash(password));
    }

    private byte[] hash(String password) {
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 120_000, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException error) {
            throw new IllegalStateException("Password hashing unavailable", error);
        } finally {
            spec.clearPassword();
        }
    }
}
