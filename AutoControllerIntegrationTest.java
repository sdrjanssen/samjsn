package com.samjsn.samjsn.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.samjsn.samjsn.dto.AutoDto;
import com.samjsn.samjsn.service.AutoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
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
class AutoControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AutoService autoService;

    @Autowired
    private ObjectMapper objectMapper;

    private AutoDto testAutoDto;

    @BeforeEach
    void setUp() {
        // Arrange - test auto maken
        testAutoDto = new AutoDto();
        testAutoDto.setId(1L);
        testAutoDto.setKenteken("AB-123-CD");
        testAutoDto.setMerk("Toyota");
        testAutoDto.setModel("Corolla");
        testAutoDto.setBouwjaar(2020);
        testAutoDto.setKlantId(1L);
    }

    @Test
    @WithMockUser(roles = "KASSAMEDEWERKER")
    void testCreateAuto_Success() throws Exception {
        // Arrange
        when(autoService.createAuto(any(AutoDto.class))).thenReturn(testAutoDto);

        // Act & Assert
        mockMvc.perform(post("/api/autos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testAutoDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.kenteken").value("AB-123-CD"))
                .andExpect(jsonPath("$.merk").value("Toyota"))
                .andExpect(jsonPath("$.model").value("Corolla"))
                .andExpect(jsonPath("$.bouwjaar").value(2020));

        verify(autoService, times(1)).createAuto(any(AutoDto.class));
    }

    @Test
    @WithMockUser(roles = "MONTEUR")
    void testCreateAuto_Forbidden() throws Exception {
        // Act & Assert - monteur mag geen auto's toevoegen
        mockMvc.perform(post("/api/autos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testAutoDto)))
                .andExpect(status().isForbidden());

        verify(autoService, never()).createAuto(any(AutoDto.class));
    }

    @Test
    @WithMockUser(roles = {"KASSAMEDEWERKER", "MONTEUR"})
    void testGetAllAutos_Success() throws Exception {
        // Arrange
        AutoDto auto2 = new AutoDto();
        auto2.setId(2L);
        auto2.setKenteken("XY-456-ZW");
        auto2.setMerk("Volkswagen");
        auto2.setModel("Golf");
        auto2.setBouwjaar(2019);
        auto2.setKlantId(1L);

        List<AutoDto> autos = Arrays.asList(testAutoDto, auto2);
        when(autoService.getAllAutos()).thenReturn(autos);

        // Act & Assert
        mockMvc.perform(get("/api/autos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].kenteken").value("AB-123-CD"))
                .andExpect(jsonPath("$[1].kenteken").value("XY-456-ZW"))
                .andExpect(jsonPath("$.length()").value(2));

        verify(autoService, times(1)).getAllAutos();
    }

    @Test
    @WithMockUser(roles = "KASSAMEDEWERKER")
    void testGetAutoById_Success() throws Exception {
        // Arrange
        when(autoService.getAutoById(1L)).thenReturn(testAutoDto);

        // Act & Assert
        mockMvc.perform(get("/api/autos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.kenteken").value("AB-123-CD"))
                .andExpect(jsonPath("$.merk").value("Toyota"));

        verify(autoService, times(1)).getAutoById(1L);
    }

    @Test
    @WithMockUser(roles = "MONTEUR")
    void testGetAutosByKlantId_Success() throws Exception {
        // Arrange
        List<AutoDto> autos = Arrays.asList(testAutoDto);
        when(autoService.getAutosByKlantId(1L)).thenReturn(autos);

        // Act & Assert
        mockMvc.perform(get("/api/autos/klant/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].kenteken").value("AB-123-CD"))
                .andExpect(jsonPath("$.length()").value(1));

        verify(autoService, times(1)).getAutosByKlantId(1L);
    }

    @Test
    @WithMockUser(roles = "KASSAMEDEWERKER")
    void testUploadAutopapieren_Success() throws Exception {
        // Arrange
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "autopapieren.pdf",
                MediaType.APPLICATION_PDF_VALUE,
                "test pdf content".getBytes()
        );

        when(autoService.uploadAutopapieren(eq(1L), any())).thenReturn("autopapieren_1234.pdf");

        // Act & Assert
        mockMvc.perform(multipart("/api/autos/1/upload")
                        .file(file)
                        .with(request -> {
                            request.setMethod("POST");
                            return request;
                        }))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("succesvol")));

        verify(autoService, times(1)).uploadAutopapieren(eq(1L), any());
    }

    @Test
    @WithMockUser(roles = "MONTEUR")
    void testUploadAutopapieren_Forbidden() throws Exception {
        // Arrange
        MockMultipartFile file = new MockMultipartFile(
                "file",
                "autopapieren.pdf",
                MediaType.APPLICATION_PDF_VALUE,
                "test pdf content".getBytes()
        );

        // Act & Assert - monteur mag geen bestanden uploaden
        mockMvc.perform(multipart("/api/autos/1/upload")
                        .file(file)
                        .with(request -> {
                            request.setMethod("POST");
                            return request;
                        }))
                .andExpect(status().isForbidden());

        verify(autoService, never()).uploadAutopapieren(any(), any());
    }

    @Test
    @WithMockUser(roles = {"KASSAMEDEWERKER", "MONTEUR"})
    void testDownloadAutopapieren_Success() throws Exception {
        // Arrange
        byte[] testContent = "test pdf content".getBytes();
        when(autoService.downloadAutopapieren(1L)).thenReturn(testContent);

        // Act & Assert
        mockMvc.perform(get("/api/autos/1/download"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_PDF))
                .andExpect(header().string("Content-Disposition", "attachment; filename=\"autopapieren.pdf\""));

        verify(autoService, times(1)).downloadAutopapieren(1L);
    }

    @Test
    void testGetAllAutos_Unauthorized() throws Exception {
        // Act & Assert - zonder login mag niet
        mockMvc.perform(get("/api/autos"))
                .andExpect(status().isUnauthorized());

        verify(autoService, never()).getAllAutos();
    }

    @Test
    @WithMockUser(roles = "KASSAMEDEWERKER")
    void testCreateAuto_ValidationError() throws Exception {
        // Arrange - ongeldige data (kenteken ontbreekt)
        AutoDto invalidAuto = new AutoDto();
        invalidAuto.setMerk("Toyota");
        invalidAuto.setModel("Corolla");
        invalidAuto.setBouwjaar(2020);
        invalidAuto.setKlantId(1L);
        // kenteken ontbreekt!

        // Act & Assert
        mockMvc.perform(post("/api/autos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidAuto)))
                .andExpect(status().isBadRequest());

        verify(autoService, never()).createAuto(any(AutoDto.class));
    }
}