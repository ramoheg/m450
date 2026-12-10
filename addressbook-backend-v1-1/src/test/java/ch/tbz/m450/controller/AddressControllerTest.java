package ch.tbz.m450.controller;

import ch.tbz.m450.repository.Address;
import ch.tbz.m450.service.AddressService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AddressController.class)
class AddressControllerTest {

    @Autowired
    private MockMvc mockMvc; // simuliert HTTP-Requests

    @MockitoBean
    private AddressService addressService;

    private Address meier;
    private Address zimmer;

    @BeforeEach
    void setUp() {
        meier  = new Address(1, "Anna",  "Meier",  "079 111 11 11", new Date());
        zimmer = new Address(2, "Carla", "Zimmer", "079 222 22 22", new Date());
    }

    @Test
    @DisplayName("POST /address erstellt eine Adresse (201)")
    void createAddress() throws Exception {
        when(addressService.save(any(Address.class))).thenReturn(meier);

        mockMvc.perform(post("/address")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":1,"firstname":"Anna","lastname":"Meier","phonenumber":"079 111 11 11"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.lastname").value("Meier"));

        verify(addressService).save(any(Address.class));
    }

    @Test
    @DisplayName("GET /address gibt alle Adressen zurück (200)")
    void getAddresses() throws Exception {
        when(addressService.getAll()).thenReturn(List.of(meier, zimmer));

        mockMvc.perform(get("/address"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].lastname").value("Meier"))
                .andExpect(jsonPath("$[1].lastname").value("Zimmer"));
    }

    @Test
    @DisplayName("GET /address/{id} gibt die Adresse zurück (200)")
    void getAddressFound() throws Exception {
        when(addressService.getAddress(1)).thenReturn(Optional.of(meier));

        mockMvc.perform(get("/address/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstname").value("Anna"));
    }

    @Test
    @DisplayName("GET /address/{id} mit unbekannter ID gibt 404")
    void getAddressNotFound() throws Exception {
        when(addressService.getAddress(42)).thenReturn(Optional.empty());

        mockMvc.perform(get("/address/42"))
                .andExpect(status().isNotFound());
    }
}
