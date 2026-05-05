package com.pablo.citas.service.impl;

import com.pablo.citas.dto.CitaMedicaRequest;
import com.pablo.citas.dto.CitaMedicaResponse;
import com.pablo.citas.entity.CitaMedica;
import com.pablo.citas.repository.CitaMedicaRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CitaMedicaServiceImplTest {

    @Mock
    private CitaMedicaRepository repository;

    @InjectMocks
    private CitaMedicaServiceImpl service;

    private CitaMedicaRequest request;
    private CitaMedica entity;

    @BeforeEach
    void setUp() {
        request = new CitaMedicaRequest("Pablo Fuentes", "Cardiologia", "Dr. Herrera",
                LocalDate.of(2026, 4, 22), "15:30", "PROGRAMADA");
        entity = CitaMedica.builder()
                .id(1L)
                .paciente("Pablo Fuentes")
                .especialidad("Cardiologia")
                .medico("Dr. Herrera")
                .fecha(LocalDate.of(2026, 4, 22))
                .hora("15:30")
                .estado("PROGRAMADA")
                .activo(true)
                .build();
    }

    @AfterEach
    void tearDown() {
        request = null;
        entity = null;
    }

    @Test
    @DisplayName("Debe crear una cita desde el servicio")
    void debeCrearCita() {
        when(repository.findAllByEspecialidadIgnoreCaseAndFechaAndActivoTrueOrderByHoraAsc("Cardiologia", LocalDate.of(2026, 4, 22)))
                .thenReturn(List.of());
        when(repository.save(any(CitaMedica.class))).thenReturn(entity);

        CitaMedicaResponse response = service.crear(request);

        assertNotNull(response);
        assertEquals("Pablo Fuentes", response.getPaciente());
        assertEquals("15:30", response.getHora());
        verify(repository, times(1)).save(any(CitaMedica.class));
    }

    @Test
    @DisplayName("Debe listar citas activas desde el servicio")
    void debeListarCitasActivas() {
        when(repository.findAllByActivoTrueOrderByFechaAscHoraAsc()).thenReturn(List.of(entity));

        List<CitaMedicaResponse> response = service.listar();

        assertEquals(1, response.size());
        assertEquals("Cardiologia", response.get(0).getEspecialidad());
        verify(repository, times(1)).findAllByActivoTrueOrderByFechaAscHoraAsc();
    }
}
