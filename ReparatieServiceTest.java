package com.samjsn.samjsn.service;

import com.samjsn.samjsn.dto.ReparatieDto;
import com.samjsn.samjsn.dto.ReparatiehandelingDto;
import com.samjsn.samjsn.model.Auto;
import com.samjsn.samjsn.model.Reparatie;
import com.samjsn.samjsn.model.Reparatiehandeling;
import com.samjsn.samjsn.repository.AutoRepository;
import com.samjsn.samjsn.repository.ReparatieRepository;
import com.samjsn.samjsn.repository.ReparatiehandelingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReparatieServiceTest {

    @Mock
    private ReparatieRepository reparatieRepository;

    @Mock
    private AutoRepository autoRepository;

    @Mock
    private ReparatiehandelingRepository reparatiehandelingRepository;

    @InjectMocks
    private ReparatieService reparatieService;

    private Reparatie testReparatie;
    private Auto testAuto;
    private ReparatieDto testReparatieDto;

    @BeforeEach
    void setUp() {
        // Arrange - test data klaarmaken
        testAuto = new Auto();
        testAuto.setId(1L);
        testAuto.setKenteken("AB-123-CD");

        testReparatie = new Reparatie();
        testReparatie.setId(1L);
        testReparatie.setAuto(testAuto);
        testReparatie.setStartdatum(LocalDate.now());
        testReparatie.setStatus("IN_BEHANDELING");
        testReparatie.setTotaalprijs(0.0);

        testReparatieDto = new ReparatieDto();
        testReparatieDto.setId(1L);
        testReparatieDto.setAutoId(1L);
        testReparatieDto.setStartdatum(LocalDate.now());
        testReparatieDto.setStatus("IN_BEHANDELING");
        testReparatieDto.setTotaalprijs(0.0);
    }

    @Test
    void testCreateReparatie_Success() {
        // Arrange
        when(autoRepository.findById(1L)).thenReturn(Optional.of(testAuto));
        when(reparatieRepository.save(any(Reparatie.class))).thenReturn(testReparatie);

        // Act
        ReparatieDto result = reparatieService.createReparatie(testReparatieDto);

        // Assert
        assertNotNull(result);
        assertEquals("IN_BEHANDELING", result.getStatus());
        assertEquals(0.0, result.getTotaalprijs());
        verify(autoRepository, times(1)).findById(1L);
        verify(reparatieRepository, times(1)).save(any(Reparatie.class));
    }

    @Test
    void testCreateReparatie_AutoNotFound() {
        // Arrange
        when(autoRepository.findById(99L)).thenReturn(Optional.empty());
        testReparatieDto.setAutoId(99L);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            reparatieService.createReparatie(testReparatieDto);
        });

        assertEquals("Auto niet gevonden", exception.getMessage());
        verify(autoRepository, times(1)).findById(99L);
        verify(reparatieRepository, never()).save(any(Reparatie.class));
    }

    @Test
    void testAddHandeling_Success() {
        // Arrange
        ReparatiehandelingDto handelingDto = new ReparatiehandelingDto();
        handelingDto.setNaam("Remschijf vervangen");
        handelingDto.setPrijs(150.0);

        Reparatiehandeling handeling = new Reparatiehandeling();
        handeling.setId(1L);
        handeling.setNaam("Remschijf vervangen");
        handeling.setPrijs(150.0);
        handeling.setReparatie(testReparatie);

        when(reparatieRepository.findById(1L)).thenReturn(Optional.of(testReparatie));
        when(reparatiehandelingRepository.save(any(Reparatiehandeling.class))).thenReturn(handeling);

        // Act
        ReparatiehandelingDto result = reparatieService.addHandeling(1L, handelingDto);

        // Assert
        assertNotNull(result);
        assertEquals("Remschijf vervangen", result.getNaam());
        assertEquals(150.0, result.getPrijs());
        verify(reparatieRepository, times(2)).findById(1L);
        verify(reparatiehandelingRepository, times(1)).save(any(Reparatiehandeling.class));
    }

    @Test
    void testUpdateStatus_Success() {
        // Arrange
        when(reparatieRepository.findById(1L)).thenReturn(Optional.of(testReparatie));
        when(reparatieRepository.save(any(Reparatie.class))).thenReturn(testReparatie);

        // Act
        ReparatieDto result = reparatieService.updateStatus(1L, "VOLTOOID");

        // Assert
        assertNotNull(result);
        assertEquals("VOLTOOID", testReparatie.getStatus());
        verify(reparatieRepository, times(1)).findById(1L);
        verify(reparatieRepository, times(1)).save(any(Reparatie.class));
    }

    @Test
    void testGetReparatieById_Success() {
        // Arrange
        when(reparatieRepository.findById(1L)).thenReturn(Optional.of(testReparatie));

        // Act
        ReparatieDto result = reparatieService.getReparatieById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("IN_BEHANDELING", result.getStatus());
        verify(reparatieRepository, times(1)).findById(1L);
    }

    @Test
    void testGetReparatieById_NotFound() {
        // Arrange
        when(reparatieRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            reparatieService.getReparatieById(99L);
        });

        assertEquals("Reparatie niet gevonden", exception.getMessage());
        verify(reparatieRepository, times(1)).findById(99L);
    }

    @Test
    void testGetReparatiesByAutoId() {
        // Arrange
        List<Reparatie> reparaties = Arrays.asList(testReparatie);
        when(reparatieRepository.findByAutoId(1L)).thenReturn(reparaties);

        // Act
        List<ReparatieDto> result = reparatieService.getReparatiesByAutoId(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("IN_BEHANDELING", result.get(0).getStatus());
        verify(reparatieRepository, times(1)).findByAutoId(1L);
    }
}
