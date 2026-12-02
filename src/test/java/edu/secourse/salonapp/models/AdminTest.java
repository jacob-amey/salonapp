package edu.secourse.salonapp.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for admin
 */
class AdminTest {

    @Test
    void constructorWithoutId_setsFieldsAndRole() {
        Admin admin = new Admin(" Alex ", " alex@salon.com ", " 555-0100 ");

        assertInstanceOf(User.class, admin);
        assertNull(admin.getId());
        assertEquals("Alex", admin.getName());
        assertEquals("alex@salon.com", admin.getEmail());
        assertEquals("555-0100", admin.getPhoneNumber());
        assertEquals("Admin", admin.getRole());
    }

    @Test
    void constructorWithId_setsIdAndFields() {
        Admin admin = new Admin(" A1 ", "Alex", "alex@salon.com", "555-0100");

        assertEquals("A1", admin.getId());
        assertEquals("Alex", admin.getName());
        assertEquals("alex@salon.com", admin.getEmail());
        assertEquals("555-0100", admin.getPhoneNumber());
        assertEquals("Admin", admin.getRole());
    }

    @Test
    void constructors_withInvalidFields_throwIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Admin(" ", "alex@salon.com", "555-0100"));

        assertThrows(IllegalArgumentException.class,
                () -> new Admin("Alex", "bad-email", "555-0100"));

        assertThrows(IllegalArgumentException.class,
                () -> new Admin("Alex", "alex@salon.com", " "));

        assertThrows(IllegalArgumentException.class,
                () -> new Admin(" ", "Alex", "alex@salon.com", "555-0100"));
    }

    @Test
    void inheritedMethods_workAsExpected() {
        Admin admin = new Admin("Alex", "alex@salon.com", "555-0100");

        admin.setId("A1");
        admin.setName("Alex Updated");
        admin.setEmail("updated@salon.com");
        admin.setPhoneNumber("555-0199");

        assertEquals("A1", admin.getId());
        assertEquals("Alex Updated", admin.getName());
        assertEquals("updated@salon.com", admin.getEmail());
        assertEquals("555-0199", admin.getPhoneNumber());

        assertThrows(IllegalStateException.class, () -> admin.setId("A2"));
    }

    @Test
    void equalsAndHashCode_workAsExpected() {
        Admin a1 = new Admin("A1", "Alex", "alex@salon.com", "555-0100");
        Admin a1Copy = new Admin("A1", "Other", "other@salon.com", "555-0101");
        Admin a2 = new Admin("A2", "Alex", "alex@salon.com", "555-0100");
        User userSameId = new User("A1", "Alex", "alex@salon.com", "555-0100");

        assertEquals(a1, a1Copy);
        assertEquals(a1.hashCode(), a1Copy.hashCode());
        assertNotEquals(a1, a2);
        assertNotEquals(a1, userSameId);
    }

    @Test
    void toString_includesAdminFields() {
        Admin admin = new Admin("A1", "Alex", "alex@salon.com", "555-0100");
        String text = admin.toString();

        assertTrue(text.contains("Admin{"));
        assertTrue(text.contains("id='A1'"));
        assertTrue(text.contains("name='Alex'"));
        assertTrue(text.contains("email='alex@salon.com'"));
        assertTrue(text.contains("phoneNumber='555-0100'"));
    }
}