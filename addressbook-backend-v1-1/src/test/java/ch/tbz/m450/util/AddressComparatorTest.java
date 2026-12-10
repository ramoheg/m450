package ch.tbz.m450.util;

import ch.tbz.m450.repository.Address;
import ch.tbz.m450.util.AddressComparator.SortField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AddressComparatorTest {

    private Address meierAnna;
    private Address meierBen;
    private Address muellerAnna;
    private Address zimmerCarla;

    @BeforeEach
    void setUp() {
        meierAnna   = new Address(1, "Anna",  "Meier",   "079 333 33 33", new Date(3000));
        meierBen    = new Address(2, "Ben",   "Meier",   "079 111 11 11", new Date(1000));
        muellerAnna = new Address(3, "Anna",  "Müller",  "079 222 22 22", new Date(2000));
        zimmerCarla = new Address(4, "Carla", "Zimmer",  "079 444 44 44", new Date(4000));
    }

    // ---------------------------------------------------------------
    // Aufgabe 1: Standard-Comparator (Nachname, dann Vorname)
    // ---------------------------------------------------------------
    @Nested
    @DisplayName("Aufgabe 1: Standard-Sortierung (Nachname, Vorname)")
    class DefaultComparator {

        private AddressComparator comparator;

        @BeforeEach
        void setUp() {
            comparator = new AddressComparator();
        }

        @Test
        @DisplayName("Kleinerer Nachname kommt zuerst")
        void smallerLastnameIsNegative() {
            assertTrue(comparator.compare(meierAnna, zimmerCarla) < 0);
        }

        @Test
        @DisplayName("Grösserer Nachname kommt danach")
        void greaterLastnameIsPositive() {
            assertTrue(comparator.compare(zimmerCarla, meierAnna) > 0);
        }

        @Test
        @DisplayName("Gleicher Nachname -> Vorname entscheidet")
        void sameLastnameComparesFirstname() {
            assertTrue(comparator.compare(meierAnna, meierBen) < 0);
            assertTrue(comparator.compare(meierBen, meierAnna) > 0);
        }

        @Test
        @DisplayName("Gleicher Name ergibt 0")
        void sameNameIsZero() {
            Address copy = new Address(99, "Anna", "Meier", "anders", new Date(0));
            assertEquals(0, comparator.compare(meierAnna, copy));
        }

        @Test
        @DisplayName("Adresse mit sich selbst verglichen ergibt 0")
        void sameObjectIsZero() {
            assertEquals(0, comparator.compare(meierAnna, meierAnna));
        }

        @Test
        @DisplayName("Gross-/Kleinschreibung wird ignoriert")
        void ignoresCase() {
            Address lower = new Address(5, "anna", "meier", null, null);
            assertEquals(0, comparator.compare(meierAnna, lower));
        }

        @Test
        @DisplayName("null-Werte werden ans Ende sortiert")
        void nullValuesAreLast() {
            Address noLastname = new Address(6, "Anna", null, null, null);
            assertTrue(comparator.compare(meierAnna, noLastname) < 0);
            assertTrue(comparator.compare(noLastname, meierAnna) > 0);
        }

        @Test
        @DisplayName("null-Adressen werden ans Ende sortiert")
        void nullAddressIsLast() {
            assertTrue(comparator.compare(meierAnna, null) < 0);
            assertTrue(comparator.compare(null, meierAnna) > 0);
            assertEquals(0, comparator.compare(null, null));
        }

        @Test
        @DisplayName("Liste wird korrekt sortiert")
        void sortsList() {
            List<Address> list = new ArrayList<>(List.of(zimmerCarla, meierBen, muellerAnna, meierAnna));

            list.sort(comparator);

            assertEquals(List.of(meierAnna, meierBen, muellerAnna, zimmerCarla), list);
        }

        @Test
        @DisplayName("Comparator ist symmetrisch (sgn(a,b) == -sgn(b,a))")
        void isSymmetric() {
            List<Address> all = List.of(meierAnna, meierBen, muellerAnna, zimmerCarla);
            for (Address a : all) {
                for (Address b : all) {
                    assertEquals(Integer.signum(comparator.compare(a, b)),
                            -Integer.signum(comparator.compare(b, a)));
                }
            }
        }
    }

    // ---------------------------------------------------------------
    // Aufgabe 2: Erweiterter Comparator mit zusätzlichen Attributen
    // ---------------------------------------------------------------
    @Nested
    @DisplayName("Aufgabe 2: Sortierung nach zusätzlichen Attributen")
    class ExtendedComparator {

        private List<Address> addresses;

        @BeforeEach
        void setUp() {
            addresses = new ArrayList<>(List.of(zimmerCarla, meierBen, muellerAnna, meierAnna));
        }

        @Test
        @DisplayName("Standard-Konstruktor nutzt LASTNAME, FIRSTNAME")
        void defaultSortFields() {
            assertEquals(List.of(SortField.LASTNAME, SortField.FIRSTNAME),
                    new AddressComparator().getSortFields());
        }

        @Test
        @DisplayName("Sortieren nach Vorname")
        void sortByFirstname() {
            addresses.sort(new AddressComparator(SortField.FIRSTNAME));

            assertEquals("Anna", addresses.get(0).getFirstname());
            assertEquals("Anna", addresses.get(1).getFirstname());
            assertEquals(meierBen, addresses.get(2));
            assertEquals(zimmerCarla, addresses.get(3));
        }

        @Test
        @DisplayName("Sortieren nach Vorname, dann Nachname")
        void sortByFirstnameThenLastname() {
            addresses.sort(new AddressComparator(SortField.FIRSTNAME, SortField.LASTNAME));

            assertEquals(List.of(meierAnna, muellerAnna, meierBen, zimmerCarla), addresses);
        }

        @Test
        @DisplayName("Sortieren nach Telefonnummer")
        void sortByPhonenumber() {
            addresses.sort(new AddressComparator(SortField.PHONENUMBER));

            assertEquals(List.of(meierBen, muellerAnna, meierAnna, zimmerCarla), addresses);
        }

        @Test
        @DisplayName("Sortieren nach Registrierungsdatum")
        void sortByRegistrationDate() {
            addresses.sort(new AddressComparator(SortField.REGISTRATION_DATE));

            assertEquals(List.of(meierBen, muellerAnna, meierAnna, zimmerCarla), addresses);
        }

        @Test
        @DisplayName("Sortieren nach ID")
        void sortById() {
            addresses.sort(new AddressComparator(SortField.ID));

            assertEquals(List.of(meierAnna, meierBen, muellerAnna, zimmerCarla), addresses);
        }

        @Test
        @DisplayName("Absteigend sortieren mit reversed()")
        void sortDescending() {
            addresses.sort(new AddressComparator(SortField.REGISTRATION_DATE).reversed());

            assertEquals(List.of(zimmerCarla, meierAnna, muellerAnna, meierBen), addresses);
        }

        @Test
        @DisplayName("Fehlendes Datum wird ans Ende sortiert")
        void nullDateIsLast() {
            Address noDate = new Address(7, "Dora", "Aebi", "000", null);
            addresses.add(0, noDate);

            addresses.sort(new AddressComparator(SortField.REGISTRATION_DATE));

            assertEquals(noDate, addresses.get(addresses.size() - 1));
        }

        @Test
        @DisplayName("Alle Felder gleich ergibt 0")
        void allFieldsEqualIsZero() {
            AddressComparator all = new AddressComparator(SortField.values());
            Address copy = new Address(1, "Anna", "Meier", "079 333 33 33", new Date(3000));

            assertEquals(0, all.compare(meierAnna, copy));
        }

        @Test
        @DisplayName("Ohne Sortierfeld wird eine Exception geworfen")
        void noSortFieldThrows() {
            assertThrows(IllegalArgumentException.class, () -> new AddressComparator(new SortField[0]));
        }
    }
}
