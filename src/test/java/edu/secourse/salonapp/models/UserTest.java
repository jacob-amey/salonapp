package edu.secourse.salonapp.models;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link User}.
 */
class UserTest {

    @Test
    void constructorWithoutId_trimsAndSetsFields() {
        User user = new User("  Alice Rivera  ", "  alice@salon.com ", " 555-0100 ");

        assertNull(user.getId());
        assertEquals("Alice Rivera", user.getName());
        assertEquals("alice@salon.com", user.getEmail());
        assertEquals("555-0100", user.getPhoneNumber());
        assertEquals("User", user.getRole());
    }

    @Test
    void constructorWithId_trimsAndSetsIdAndFields() {
        User user = new User(" U1 ", " Bob Lee ", "bob@salon.com", "555-0101");

        assertEquals("U1", user.getId());
        assertEquals("Bob Lee", user.getName());
        assertEquals("bob@salon.com", user.getEmail());
        assertEquals("555-0101", user.getPhoneNumber());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void constructor_withBlankOrNullName_throwsIllegalArgumentException(String invalidName) {
        assertThrows(IllegalArgumentException.class,
                () -> new User(invalidName, "alice@salon.com", "555-0100"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "invalid-email", "@salon.com", "alice@"})
    void constructor_withInvalidEmail_throwsIllegalArgumentException(String invalidEmail) {
        assertThrows(IllegalArgumentException.class,
                () -> new User("Alice", invalidEmail, "555-0100"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\n"})
    void constructor_withBlankOrNullPhone_throwsIllegalArgumentException(String invalidPhone) {
        assertThrows(IllegalArgumentException.class,
                () -> new User("Alice", "alice@salon.com", invalidPhone));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void constructorWithId_withBlankOrNullId_throwsIllegalArgumentException(String invalidId) {
        assertThrows(IllegalArgumentException.class,
                () -> new User(invalidId, "Alice", "alice@salon.com", "555-0100"));
    }

    @Test
    void setId_whenUnassigned_setsTrimmedId() {
        User user = new User("Alice", "alice@salon.com", "555-0100");

        user.setId("  U42 ");

        assertEquals("U42", user.getId());
    }

    @Test
    void setId_whenInvalidOrAlreadyAssigned_throwsExpectedException() {
        User unassigned = new User("Alice", "alice@salon.com", "555-0100");
        assertThrows(IllegalArgumentException.class, () -> unassigned.setId(null));
        assertThrows(IllegalArgumentException.class, () -> unassigned.setId("   "));
        assertNull(unassigned.getId());

        unassigned.setId("U1");
        assertThrows(IllegalStateException.class, () -> unassigned.setId("U2"));
        assertEquals("U1", unassigned.getId());

        User assigned = new User("U9", "Bob", "bob@salon.com", "555-0101");
        assertThrows(IllegalStateException.class, () -> assigned.setId("U10"));
        assertEquals("U9", assigned.getId());
    }

    @Test
    void setters_updateTrimmedValuesAndRejectInvalidInput() {
        User user = new User("U1", "Alice", "alice@salon.com", "555-0100");

        user.setName("  Alice Updated  ");
        user.setEmail("  new@salon.com ");
        user.setPhoneNumber(" 555-0199 ");

        assertEquals("Alice Updated", user.getName());
        assertEquals("new@salon.com", user.getEmail());
        assertEquals("555-0199", user.getPhoneNumber());

        assertThrows(IllegalArgumentException.class, () -> user.setName("  "));
        assertThrows(IllegalArgumentException.class, () -> user.setEmail("missing-at"));
        assertThrows(IllegalArgumentException.class, () -> user.setPhoneNumber(null));

        assertEquals("Alice Updated", user.getName());
        assertEquals("new@salon.com", user.getEmail());
        assertEquals("555-0199", user.getPhoneNumber());
    }

    @Test
    void equalsAndHashCode_followIdAndClassIdentityRules() {
        User userA1 = new User("U1", "Alice", "alice@salon.com", "555-0100");
        User userA2 = new User("U1", "Alice Different", "other@salon.com", "555-0999");
        User userB = new User("U2", "Bob", "bob@salon.com", "555-0101");
        User unsaved1 = new User("Unsaved One", "u1@salon.com", "555-0102");
        User unsaved2 = new User("Unsaved Two", "u2@salon.com", "555-0103");
        Stylist stylistSameId = new Stylist("U1", "Carla", "carla@salon.com", "555-0104");

        assertEquals(userA1, userA1);
        assertEquals(userA1, userA2);
        assertEquals(userA1.hashCode(), userA2.hashCode());

        assertNotEquals(userA1, null);
        assertNotEquals(userA1, "U1");
        assertNotEquals(userA1, stylistSameId);
        assertNotEquals(userA1, userB);

        assertNotEquals(unsaved1, unsaved2);
        assertNotEquals(unsaved1, userA1);
        assertNotEquals(userA1, unsaved1);
        assertEquals(unsaved1.hashCode(), unsaved1.hashCode());
    }

    @Test
    void toString_includesRoleAndAllFields() {
        User user = new User("U7", "Alice", "alice@salon.com", "555-0100");
        String text = user.toString();

        assertTrue(text.contains("User{"));
        assertTrue(text.contains("id='U7'"));
        assertTrue(text.contains("name='Alice'"));
        assertTrue(text.contains("email='alice@salon.com'"));
        assertTrue(text.contains("phoneNumber='555-0100'"));
    }
}
