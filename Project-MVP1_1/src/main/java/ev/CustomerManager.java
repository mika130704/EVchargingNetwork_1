package ev;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public final class CustomerManager {
    private final Map<Integer, Customer> customers = new HashMap<>();
    private final Map<String, Customer> customersByEmail = new HashMap<>();

    public Customer register(int id, String name, String email, String password) {
        return createCustomer(id, name, email, password, new BigDecimal("0.00"));
    }

    public Customer createCustomer(int id, String name, String email, String password, BigDecimal balance) {
        String normalizedEmail = User.normalizeEmail(email);
        if (customersByEmail.containsKey(normalizedEmail)) {
            throw new IllegalArgumentException("Email already registered");
        }
        if (customers.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate customer: " + id);
        }
        Customer customer = new Customer(id, name, normalizedEmail, password, new PrepaidAccount(id, balance));
        customers.put(id, customer);
        customersByEmail.put(normalizedEmail, customer);
        return customer;
    }

    public Customer getCustomer(int id) {
        Customer customer = customers.get(id);
        if (customer == null) {
            throw new IllegalArgumentException("Unknown customer: " + id);
        }
        return customer;
    }

    public Customer login(String email, String password) {
        Customer customer = customersByEmail.get(User.normalizeEmail(email));
        if (customer == null || !customer.matchesPassword(password)) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        return customer;
    }

    public Customer accountOverview(Customer signedInCustomer) {
        if (signedInCustomer == null || customers.get(signedInCustomer.userId()) != signedInCustomer) {
            throw new IllegalArgumentException("Customer login required");
        }
        return signedInCustomer;
    }
}
