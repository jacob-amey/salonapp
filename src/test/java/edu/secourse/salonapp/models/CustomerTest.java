package edu.secourse.salonapp.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the Customer role and its inherited User behavior.
 */
class CustomerTest {

    private static final String NAME = "Jamie Rivera";
    private static final String EMAIL = "jamie@salon.example";
    private static final String PHONE = "555-0100";

    @Test
    void constructorWithoutId_setsContactDetailsAndRole() {
        // Use the base type as UserService does.
        User customer = new Customer(" Jamie Rivera ", " jamie@salon.example ", " 555-0100 ");

        assertNull(customer.getId());
        assertEquals(NAME, customer.getName());
        assertEquals(EMAIL, customer.getEmail());
        assertEquals(PHONE, customer.getPhoneNumber());
        assertEquals("Customer", customer.getRole());
    }

    @Test
    void constructorWithId_setsIdAndContactDetails() {
        Customer customer = new Customer(" C1 ", NAME, EMAIL, PHONE);

        assertEquals("C1", customer.getId());
        assertEquals(NAME, customer.getName());
        assertEquals(EMAIL, customer.getEmail());
        assertEquals(PHONE, customer.getPhoneNumber());
    }

    @Test
    void constructors_rejectInvalidValues() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(" ", EMAIL, PHONE));
        assertThrows(IllegalArgumentException.class, () -> new Customer(NAME, EMAIL, null));
        assertThrows(IllegalArgumentException.class,
                () -> new Customer("C1", NAME, "bad-email", PHONE));
        assertThrows(IllegalArgumentException.class,
                () -> new Customer(" ", NAME, EMAIL, PHONE));
    }

    @Test
    void toString_usesCustomerRole() {
        Customer customer = new Customer("C1", NAME, EMAIL, PHONE);

        assertTrue(customer.toString().startsWith("Customer{"));
    }

    @Test
    void equalsAndHashCode_useUserTypeAndId() {
        Customer customer = new Customer("C1", NAME, EMAIL, PHONE);
        Customer sameCustomer = new Customer("C1", "Jamie Chen", EMAIL, PHONE);
        Customer otherCustomer = new Customer("C2", NAME, EMAIL, PHONE);
        User adminWithSameId = new Admin("C1", NAME, EMAIL, PHONE);

        assertEquals(customer, sameCustomer);
        assertEquals(customer.hashCode(), sameCustomer.hashCode());
        assertNotEquals(customer, otherCustomer);
        assertNotEquals(customer, adminWithSameId);
    }
}