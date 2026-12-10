package ch.tbz.m450.service;

import ch.tbz.m450.repository.Address;
import ch.tbz.m450.repository.AddressRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AddressServiceTest {

    @Mock
    private AddressRepository addressRepository; // Fake-Repository

    @InjectMocks
    private AddressService addressService; // bekommt den Mock im Konstruktor

    private Address meier;
    private Address zimmer;
    private Address mueller;

    @BeforeEach
    void setUp() {
        meier   = new Address(1, "Anna",  "Meier",  "079 111 11 11", new Date());
        zimmer  = new Address(2, "Carla", "Zimmer", "079 222 22 22", new Date());
        mueller = new Address(3, "Ben",   "Müller", "079 333 33 33", new Date());
    }

    @Test
    @DisplayName("save() speichert über das Repository und gibt die Adresse zurück")
    void saveDelegatesToRepository() {
        when(addressRepository.save(meier)).thenReturn(meier);

        Address result = addressService.save(meier);

        assertSame(meier, result);
        verify(addressRepository, times(1)).save(meier);
        verifyNoMoreInteractions(addressRepository);
    }

    @Test
    @DisplayName("getAll() gibt die Adressen sortiert zurück")
    void getAllReturnsSortedList() {
        when(addressRepository.findAll()).thenReturn(List.of(zimmer, meier, mueller));

        List<Address> result = addressService.getAll();

        assertEquals(List.of(meier, mueller, zimmer), result);
        verify(addressRepository).findAll();
    }

    @Test
    @DisplayName("getAll() mit leerer Datenbank gibt leere Liste zurück")
    void getAllEmpty() {
        when(addressRepository.findAll()).thenReturn(List.of());

        assertTrue(addressService.getAll().isEmpty());
    }

    @Test
    @DisplayName("getAddress() findet vorhandene Adresse")
    void getAddressFound() {
        when(addressRepository.findById(1)).thenReturn(Optional.of(meier));

        Optional<Address> result = addressService.getAddress(1);

        assertTrue(result.isPresent());
        assertEquals("Meier", result.get().getLastname());
        verify(addressRepository).findById(1);
    }

    @Test
    @DisplayName("getAddress() mit unbekannter ID gibt leeres Optional zurück")
    void getAddressNotFound() {
        when(addressRepository.findById(42)).thenReturn(Optional.empty());

        assertTrue(addressService.getAddress(42).isEmpty());
    }
}
