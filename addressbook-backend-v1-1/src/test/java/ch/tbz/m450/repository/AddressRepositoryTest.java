package ch.tbz.m450.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AddressRepositoryTest {

    @Autowired
    private AddressRepository addressRepository;

    private Address address;

    @BeforeEach
    void setUp() {
        address = new Address(1, "Anna", "Meier", "079 111 11 11", new Date());
    }

    @Test
    @DisplayName("Adresse speichern und per ID finden")
    void saveAndFindById() {
        addressRepository.save(address);

        Optional<Address> found = addressRepository.findById(1);

        assertTrue(found.isPresent());
        assertEquals("Meier", found.get().getLastname());
    }

    @Test
    @DisplayName("findAll() liefert alle gespeicherten Adressen")
    void findAll() {
        addressRepository.save(address);
        addressRepository.save(new Address(2, "Ben", "Zimmer", "079 222 22 22", new Date()));

        List<Address> all = addressRepository.findAll();

        assertEquals(2, all.size());
    }

    @Test
    @DisplayName("Unbekannte ID liefert leeres Optional")
    void findByUnknownId() {
        assertTrue(addressRepository.findById(999).isEmpty());
    }
}
