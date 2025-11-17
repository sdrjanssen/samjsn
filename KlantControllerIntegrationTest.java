package com.samjsn.samjsn.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.samjsn.samjsn.dto.KlantDto;
import com.samjsn.samjsn.service.KlantService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class KlantControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private KlantService klantService;

    @Autowired
    private ObjectMapper objectMapper;

    private KlantDto testKlantDto;

    @BeforeEach
    void setUp() {
        // Arrange - maak test data
        testKlantDto = new KlantDto();
        testKlantDto.setId(1L);
        testKlantDto.setNaam("Jan Jansen");
        testKlantDto.setTelefoonnummer("0612345678");
        testKlantDto.setEmail("jan@test.nl");
    }

    @Test
    @WithMockUser(roles = "KASSAMEDEWERKER")
    void testCreateKlant_Success() throws Exception {
        // Arrange
        when(klantService.createKlant(any(KlantDto.class))).thenReturn(testKlantDto);

        // Act & Assert
        mockMvc.perform(post("/api/klanten")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testKlantDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.naam").value("Jan Jansen"))
                .andExpect(jsonPath("$.telefoonnummer").value("0612345678"))
                .andExpect(jsonPath("$.email").value("jan@test.nl"));

        verify(klantService, times(1)).createKlant(any(KlantDto.class));
    }

    @Test
    @WithMockUser(roles = "MONTEUR")
    void testCreateKlant_Forbidden() throws Exception {
        // Act & Assert - monteur mag geen klanten maken
        mockMvc.perform(post("/api/klanten")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testKlantDto)))
                .andExpect(status().isForbidden());

        verify(klantService, never()).createKlant(any(KlantDto.class));
    }

    @Test
    @WithMockUser(roles = {"KASSAMEDEWERKER", "MONTEUR"})
    void testGetAllKlanten_Success() throws Exception {
        // Arrange
        KlantDto klant2 = new KlantDto();
        klant2.setId(2L);
        klant2.setNaam("Marie Pieters");
        klant2.setTelefoonnummer("0687654321");
        klant2.setEmail("marie@test.nl");

        List<KlantDto> klanten = Arrays.asList(testKlantDto, klant2);
        when(klantService.getAllKlanten()).thenReturn(klanten);

        // Act & Assert
        mockMvc.perform(get("/api/klanten"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].naam").value("Jan Jansen"))
                .andExpect(jsonPath("$[1].naam").value("Marie Pieters"))
                .andExpect(jsonPath("$.length()").value(2));

        verify(klantService, times(1)).getAllKlanten();
    }

    @Test
    void testGetAllKlanten_Unauthorized() throws Exception {
        // Act & Assert - zonder login mag niet
        mockMvc.perform(get("/api/klanten"))
                .andExpect(status().isUnauthorized());

        verify(klantService, never()).getAllKlanten();
    }

    @Test
    @WithMockUser(roles = "KASSAMEDEWERKER")
    void testGetKlantById_Success() throws Exception {
        // Arrange
        when(klantService.getKlantById(1L)).thenReturn(testKlantDto);

        // Act & Assert
        mockMvc.perform(get("/api/klanten/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.naam").value("Jan Jansen"));

        verify(klantService, times(1)).getKlantById(1L);
    }

    @Test
    @WithMockUser(roles = "KASSAMEDEWERKER")
    void testUpdateKlant_Success() throws Exception {
        // Arrange
        KlantDto updateDto = new KlantDto();
        updateDto.setNaam("Jan Pietersen");
        updateDto.setTelefoonnummer("0611111111");
        updateDto.setEmail("jan.pietersen@test.nl");

        KlantDto updatedKlant = new KlantDto();
        updatedKlant.setId(1L);
        updatedKlant.setNaam("Jan Pietersen");
        updatedKlant.setTelefoonnummer("0611111111");
        updatedKlant.setEmail("jan.pietersen@test.nl");

        when(klantService.updateKlant(eq(1L), any(KlantDto.class))).thenReturn(updatedKlant);

        // Act & Assert
        mockMvc.perform(put("/api/klanten/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naam").value("Jan Pietersen"))
                .andExpect(jsonPath("$.telefoonnummer").value("0611111111"));

        verify(klantService, times(1)).updateKlant(eq(1L), any(KlantDto.class));
    }

    @Test
    @WithMockUser(roles = "KASSAMEDEWERKER")
    void testDeleteKlant_Success() throws Exception {
        // Arrange
        doNothing().when(klantService).deleteKlant(1L);

        // Act & Assert
        mockMvc.perform(delete("/api/klanten/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Klant succesvol verwijderd"));

        verify(klantService, times(1)).deleteKlant(1L);
    }

    @Test
    @WithMockUser(roles = "KASSAMEDEWERKER")
    void testCreateKlant_ValidationError() throws Exception {
        // Arrange - ongeldige data (lege naam)
        KlantDto invalidKlant = new KlantDto();
        invalidKlant.setNaam("");  // Lege naam
        invalidKlant.setTelefoonnummer("0612345678");
        invalidKlant.setEmail("test@test.nl");

        // Act & Assert
        mockMvc.perform(post("/api/klanten")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidKlant)))
                .andExpect(status().isBadRequest());

        verify(klantService, never()).createKlant(any(KlantDto.class));
    }
}