package ch.tbz.m450.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests für die Entity Address: Adressen erstellen und Werte prüfen.
 */
class AddressTest {

    private Date registrationDate;
    private Address address;

    @BeforeEach
    void setUp() {
        // Läuft vor jedem Test -> jeder Test bekommt eine frische Adresse
        registrationDate = new Date(1_700_000_000_000L);
        address = new Address(1, "Ramon", "Hegner", "+41 79 123 45 67", registrationDate);
    }

    @Test
    @DisplayName("Adresse mit All-Args-Konstruktor erstellen")
    void createAddressWithAllArgsConstructor() {
        assertEquals(1, address.getId());
        assertEquals("Ramon", address.getFirstname());
        assertEquals("Hegner", address.getLastname());
        assertEquals("+41 79 123 45 67", address.getPhonenumber());
        assertEquals(registrationDate, address.getRegistrationDate());
    }

    @Test
    @DisplayName("Leere Adresse mit No-Args-Konstruktor erstellen")
    void createAddressWithNoArgsConstructor() {
        Address empty = new Address();

        assertEquals(0, empty.getId());
        assertNull(empty.getFirstname());
        assertNull(empty.getLastname());
        assertNull(empty.getPhonenumber());
        assertNull(empty.getRegistrationDate());
    }

    @Test
    @DisplayName("Setter ändern die Werte")
    void settersChangeValues() {
        Date newDate = new Date(1_800_000_000_000L);

        address.setId(2);
        address.setFirstname("Anna");
        address.setLastname("Muster");
        address.setPhonenumber("044 000 00 00");
        address.setRegistrationDate(newDate);

        assertEquals(2, address.getId());
        assertEquals("Anna", address.getFirstname());
        assertEquals("Muster", address.getLastname());
        assertEquals("044 000 00 00", address.getPhonenumber());
        assertEquals(newDate, address.getRegistrationDate());
    }
}
