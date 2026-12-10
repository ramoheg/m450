package ch.tbz.m450.util;

import ch.tbz.m450.repository.Address;

import java.util.Comparator;
import java.util.Date;
import java.util.List;

/**
 * Vergleicht zwei Adressen.
 *
 * Standard (Aufgabe 1): zuerst nach Nachname, bei Gleichheit nach Vorname
 * (beides ohne Gross-/Kleinschreibung).
 *
 * Erweiterung (Aufgabe 2): Über den Konstruktor kann man selbst bestimmen,
 * nach welchen Attributen in welcher Reihenfolge verglichen wird, z.B.
 * {@code new AddressComparator(SortField.REGISTRATION_DATE, SortField.LASTNAME)}.
 * Mit {@link #reversed()} (kommt von Comparator) lässt sich absteigend sortieren.
 *
 * null-Werte werden immer ans Ende sortiert.
 */
public class AddressComparator implements Comparator<Address> {

    /** Attribute, nach denen verglichen werden kann. */
    public enum SortField {
        LASTNAME,
        FIRSTNAME,
        PHONENUMBER,
        REGISTRATION_DATE,
        ID
    }

    private final List<SortField> sortFields;

    /** Standard: Nachname, dann Vorname. */
    public AddressComparator() {
        this(SortField.LASTNAME, SortField.FIRSTNAME);
    }

    /** Vergleicht nach den angegebenen Feldern, in dieser Reihenfolge. */
    public AddressComparator(SortField... sortFields) {
        if (sortFields == null || sortFields.length == 0) {
            throw new IllegalArgumentException("Mindestens ein Sortierfeld angeben");
        }
        this.sortFields = List.of(sortFields);
    }

    public List<SortField> getSortFields() {
        return sortFields;
    }

    @Override
    public int compare(Address a1, Address a2) {
        // Ganze Adresse null -> ans Ende
        if (a1 == a2) return 0;
        if (a1 == null) return 1;
        if (a2 == null) return -1;

        for (SortField field : sortFields) {
            int result = compareByField(a1, a2, field);
            if (result != 0) {
                return result; // erstes Feld, das sich unterscheidet, entscheidet
            }
        }
        return 0;
    }

    private int compareByField(Address a1, Address a2, SortField field) {
        return switch (field) {
            case LASTNAME -> compareStrings(a1.getLastname(), a2.getLastname());
            case FIRSTNAME -> compareStrings(a1.getFirstname(), a2.getFirstname());
            case PHONENUMBER -> compareStrings(a1.getPhonenumber(), a2.getPhonenumber());
            case REGISTRATION_DATE -> compareDates(a1.getRegistrationDate(), a2.getRegistrationDate());
            case ID -> Integer.compare(a1.getId(), a2.getId());
        };
    }

    private static int compareStrings(String s1, String s2) {
        return Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER).compare(s1, s2);
    }

    private static int compareDates(Date d1, Date d2) {
        return Comparator.nullsLast(Comparator.<Date>naturalOrder()).compare(d1, d2);
    }
}
