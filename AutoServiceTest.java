package com.samjsn.samjsn.service;

import com.samjsn.samjsn.dto.AutoDto;
import com.samjsn.samjsn.model.Auto;
import com.samjsn.samjsn.model.Klant;
import com.samjsn.samjsn.repository.AutoRepository;
import com.samjsn.samjsn.repository.KlantRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AutoServiceTest {

    @Mock
    private AutoRepository autoRepository;

    @Mock
    private KlantRepository klantRepository;

    @InjectMocks
    private AutoService autoService;

    private Auto testAuto;
    private Klant testKlant;
    private AutoDto testAutoDto;

    @BeforeEach
    void setUp() {
        // Arrange - simpele test data
        testKlant = new Klant();
        testKlant.setId(1L);
        testKlant.setNaam("Test Klant");

        testAuto = new Auto();
        testAuto.setId(1L);
        testAuto.setKenteken("AA-11-BB");
        testAuto.setMerk("Toyota");
        testAuto.setModel("Corolla");
        testAuto.setBouwjaar(2020);
        testAuto.setKlant(testKlant);

        testAutoDto = new AutoDto();
        testAutoDto.setKenteken("AA-11-BB");
        testAutoDto.setMerk("Toyota");
        testAutoDto.setModel("Corolla");
        testAutoDto.setBouwjaar(2020);
        testAutoDto.setKlantId(1L);
    }

    @Test
    void testCreateAuto() {
        // Arrange
        when(klantRepository.findById(1L)).thenReturn(Optional.of(testKlant));
        when(autoRepository.save(any(Auto.class))).thenReturn(testAuto);

        // Act
        AutoDto result = autoService.createAuto(testAutoDto);

        // Assert
        assertNotNull(result);
        assertEquals("AA-11-BB", result.getKenteken());
    }

    @Test
    void testGetAllAutos() {
        // Arrange
        List<Auto> autos = Arrays.asList(testAuto);
        when(autoRepository.findAll()).thenReturn(autos);

        // Act
        List<AutoDto> result = autoService.getAllAutos();

        // Assert
        assertEquals(1, result.size());
    }

    @Test
    void testGetAutoById() {
        // Arrange
        when(autoRepository.findById(1L)).thenReturn(Optional.of(testAuto));

        // Act
        AutoDto result = autoService.getAutoById(1L);

        // Assert
        assertNotNull(result);
        assertEquals("AA-11-BB", result.getKenteken());
    }

    @Test
    void testGetAutosByKlantId() {
        // Arrange
        List<Auto> autos = Arrays.asList(testAuto);
        when(autoRepository.findByKlantId(1L)).thenReturn(autos);

        // Act
        List<AutoDto> result = autoService.getAutosByKlantId(1L);

        // Assert
        assertEquals(1, result.size());
    }

    @Test
    void testAutoNietGevonden() {
        // Arrange
        when(autoRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            autoService.getAutoById(99L);
        });
    }
}