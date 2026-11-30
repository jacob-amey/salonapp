package edu.secourse.salonapp.models;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link Stylist}.
 */
class StylistTest {

    @Test
    void constructorWithoutId_setsDefaultSpecialtyAndAvailability() {
        Stylist stylist = new Stylist(" Carla ", " carla@salon.com ", " 555-0200 ");

        assertInstanceOf(User.class, stylist);
        assertNull(stylist.getId());
        assertEquals("Carla", stylist.getName());
        assertEquals("carla@salon.com", stylist.getEmail());
        assertEquals("555-0200", stylist.getPhoneNumber());
        assertEquals("General", stylist.getSpecialty());
        assertTrue(stylist.isAvailable());
        assertEquals("Stylist", stylist.getRole());
    }

    @Test
    void constructorWithoutIdAndWithSpecialty_setsAllFields() {
        Stylist stylist = new Stylist("Dana", "dana@salon.com", "555-0201", " Coloring ", false);

        assertNull(stylist.getId());
        assertEquals("Dana", stylist.getName());
        assertEquals("dana@salon.com", stylist.getEmail());
        assertEquals("555-0201", stylist.getPhoneNumber());
        assertEquals("Coloring", stylist.getSpecialty());
        assertFalse(stylist.isAvailable());
        assertEquals("Stylist", stylist.getRole());
    }

    @Test
    void constructorWithId_setsDefaultSpecialtyAndAvailability() {
        Stylist stylist = new Stylist(" S1 ", "Eli", "eli@salon.com", "555-0202");

        assertEquals("S1", stylist.getId());
        assertEquals("Eli", stylist.getName());
        assertEquals("General", stylist.getSpecialty());
        assertTrue(stylist.isAvailable());
    }

    @Test
    void fullConstructor_setsAndTrimsAllFields() {
        Stylist stylist = new Stylist(" S2 ", " Fay ", " fay@salon.com ", " 555-0203 ", " Balayage ", true);

        assertEquals("S2", stylist.getId());
        assertEquals("Fay", stylist.getName());
        assertEquals("fay@salon.com", stylist.getEmail());
        assertEquals("555-0203", stylist.getPhoneNumber());
        assertEquals("Balayage", stylist.getSpecialty());
        assertTrue(stylist.isAvailable());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void constructors_withInvalidSpecialty_throwIllegalArgumentException(String invalidSpecialty) {
        assertThrows(IllegalArgumentException.class,
                () -> new Stylist("Carla", "carla@salon.com", "555-0200", invalidSpecialty, true));
        assertThrows(IllegalArgumentException.class,
                () -> new Stylist("S1", "Carla", "carla@salon.com", "555-0200", invalidSpecialty, false));
    }

    @Test
    void constructors_withInvalidBaseFields_throwIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Stylist(" ", "carla@salon.com", "555-0200", "Coloring", true));
        assertThrows(IllegalArgumentException.class,
                () -> new Stylist("S1", "Carla", "bad-email", "555-0200", "Coloring", true));
        assertThrows(IllegalArgumentException.class,
                () -> new Stylist(" ", "Carla", "carla@salon.com", "555-0200"));
    }

    @Test
    void setSpecialty_updatesTrimmedValueAndRejectsBlank() {
        Stylist stylist = new Stylist("S1", "Carla", "carla@salon.com", "555-0200");

        stylist.setSpecialty("  Braiding  ");
        assertEquals("Braiding", stylist.getSpecialty());

        assertThrows(IllegalArgumentException.class, () -> stylist.setSpecialty(null));
        assertThrows(IllegalArgumentException.class, () -> stylist.setSpecialty("   "));
        assertEquals("Braiding", stylist.getSpecialty());
    }

    @Test
    void setAvailable_updatesAvailability() {
        Stylist stylist = new Stylist("S1", "Carla", "carla@salon.com", "555-0200");
        assertTrue(stylist.isAvailable());

        stylist.setAvailable(false);
        assertFalse(stylist.isAvailable());

        stylist.setAvailable(true);
        assertTrue(stylist.isAvailable());
    }

    @Test
    void inheritedMethodsAndEquality_workAsExpected() {
        Stylist s1 = new Stylist("Carla", "carla@salon.com", "555-0200");
        s1.setId("S1");
        s1.setName("Carla Updated");
        s1.setEmail("updated@salon.com");
        s1.setPhoneNumber("555-0999");

        Stylist s1Copy = new Stylist("S1", "Other", "other@salon.com", "555-0000");
        Stylist s2 = new Stylist("S2", "Carla Updated", "updated@salon.com", "555-0999");
        User userSameId = new User("S1", "Carla Updated", "updated@salon.com", "555-0999");

        assertEquals(s1, s1Copy);
        assertEquals(s1.hashCode(), s1Copy.hashCode());
        assertNotEquals(s1, s2);
        assertNotEquals(s1, userSameId);
        assertThrows(IllegalStateException.class, () -> s1.setId("S99"));
    }

    @Test
    void toString_includesStylistFields() {
        Stylist stylist = new Stylist("S5", "Carla", "carla@salon.com", "555-0200", "Cuts", false);
        String text = stylist.toString();

        assertTrue(text.contains("Stylist{"));
        assertTrue(text.contains("id='S5'"));
        assertTrue(text.contains("name='Carla'"));
        assertTrue(text.contains("email='carla@salon.com'"));
        assertTrue(text.contains("phoneNumber='555-0200'"));
        assertTrue(text.contains("specialty='Cuts'"));
        assertTrue(text.contains("available=false"));
    }
}
