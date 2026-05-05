package com.pablo.citas.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.citas.dto.CitaMedicaRequest;
import com.pablo.citas.dto.CitaMedicaResponse;
import com.pablo.citas.service.CitaMedicaService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CitaMedicaController.class)
class CitaMedicaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CitaMedicaService service;

    private CitaMedicaRequest request;
    private CitaMedicaResponse response;

    @BeforeEach
    void setUp() {
        request = new CitaMedicaRequest("Pablo Fuentes", "Cardiologia", "Dr. Herrera",
                LocalDate.of(2026, 4, 22), "15:30", "PROGRAMADA");
        response = CitaMedicaResponse.builder()
                .id(1L)
                .paciente("Pablo Fuentes")
                .especialidad("Cardiologia")
                .medico("Dr. Herrera")
                .fecha(LocalDate.of(2026, 4, 22))
                .hora("15:30")
                .estado("PROGRAMADA")
                .build();
    }

    @AfterEach
    void tearDown() {
        request = null;
        response = null;
    }

    @Test
    @DisplayName("Debe retornar una cita con enlaces HATEOAS")
    void debeRetornarCitaConEnlaces() throws Exception {
        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/citas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.paciente").value("Pablo Fuentes"))
                .andExpect(jsonPath("$._links.self.href").exists())
                .andExpect(jsonPath("$._links.citas.href").exists())
                .andExpect(jsonPath("$._links.disponibilidad.href").exists());
    }

    @Test
    @DisplayName("Debe crear una cita y retornar enlace self")
    void debeCrearCitaYRetornarEnlace() throws Exception {
        when(service.crear(request)).thenReturn(response);

        mockMvc.perform(post("/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$._links.self.href").exists());
    }
}
