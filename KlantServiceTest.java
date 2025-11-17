package com.samjsn.samjsn.service;

import com.samjsn.samjsn.dto.KlantDto;
import com.samjsn.samjsn.model.Klant;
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
class KlantServiceTest {

    @Mock
    private KlantRepository klantRepository;

    @InjectMocks
    private KlantService klantService;

    private Klant testKlant;
    private KlantDto testKlantDto;

    @BeforeEach
    void setUp() {
        // Arrange - test data maken
        testKlant = new Klant();
        testKlant.setId(1L);
        testKlant.setNaam("Jan Jansen");
        testKlant.setTelefoonnummer("0612345678");
        testKlant.setEmail("jan@test.nl");

        testKlantDto = new KlantDto();
        testKlantDto.setId(1L);
        testKlantDto.setNaam("Jan Jansen");
        testKlantDto.setTelefoonnummer("0612345678");
        testKlantDto.setEmail("jan@test.nl");
    }

    @Test
    void testCreateKlant() {
        // Arrange
        when(klantRepository.save(any(Klant.class))).thenReturn(testKlant);

        // Act
        KlantDto result = klantService.createKlant(testKlantDto);

        // Assert
        assertNotNull(result);
        assertEquals("Jan Jansen", result.getNaam());
        assertEquals("0612345678", result.getTelefoonnummer());
        assertEquals("jan@test.nl", result.getEmail());
        verify(klantRepository, times(1)).save(any(Klant.class));
    }

    @Test
    void testGetAllKlanten() {
        // Arrange
        Klant klant2 = new Klant();
        klant2.setId(2L);
        klant2.setNaam("Marie Pieters");
        klant2.setTelefoonnummer("0687654321");
        klant2.setEmail("marie@test.nl");

        List<Klant> klanten = Arrays.asList(testKlant, klant2);
        when(klantRepository.findAll()).thenReturn(klanten);

        // Act
        List<KlantDto> result = klantService.getAllKlanten();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Jan Jansen", result.get(0).getNaam());
        assertEquals("Marie Pieters", result.get(1).getNaam());
        verify(klantRepository, times(1)).findAll();
    }

    @Test
    void testGetKlantById_Success() {
        // Arrange
        when(klantRepository.findById(1L)).thenReturn(Optional.of(testKlant));

        // Act
        KlantDto result = klantService.getKlantById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Jan Jansen", result.getNaam());
        verify(klantRepository, times(1)).findById(1L);
    }

    @Test
    void testGetKlantById_NotFound() {
        // Arrange
        when(klantRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            klantService.getKlantById(99L);
        });

        assertEquals("Klant niet gevonden met id: 99", exception.getMessage());
        verify(klantRepository, times(1)).findById(99L);
    }

    @Test
    void testUpdateKlant_Success() {
        // Arrange
        KlantDto updateDto = new KlantDto();
        updateDto.setNaam("Jan Pietersen");
        updateDto.setTelefoonnummer("0611111111");
        updateDto.setEmail("jan.pietersen@test.nl");

        Klant updatedKlant = new Klant();
        updatedKlant.setId(1L);
        updatedKlant.setNaam("Jan Pietersen");
        updatedKlant.setTelefoonnummer("0611111111");
        updatedKlant.setEmail("jan.pietersen@test.nl");

        when(klantRepository.findById(1L)).thenReturn(Optional.of(testKlant));
        when(klantRepository.save(any(Klant.class))).thenReturn(updatedKlant);

        // Act
        KlantDto result = klantService.updateKlant(1L, updateDto);

        // Assert
        assertNotNull(result);
        assertEquals("Jan Pietersen", result.getNaam());
        assertEquals("0611111111", result.getTelefoonnummer());
        assertEquals("jan.pietersen@test.nl", result.getEmail());
        verify(klantRepository, times(1)).findById(1L);
        verify(klantRepository, times(1)).save(any(Klant.class));
    }

    @Test
    void testDeleteKlant() {
        // Arrange
        when(klantRepository.existsById(1L)).thenReturn(true);

        // Act
        klantService.deleteKlant(1L);

        // Assert
        verify(klantRepository, times(1)).existsById(1L);
        verify(klantRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteKlant_NotFound() {
        // Arrange
        when(klantRepository.existsById(99L)).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            klantService.deleteKlant(99L);
        });

        assertEquals("Klant niet gevonden met id: 99", exception.getMessage());
        verify(klantRepository, times(1)).existsById(99L);
        verify(klantRepository, never()).deleteById(99L);
    }
}
