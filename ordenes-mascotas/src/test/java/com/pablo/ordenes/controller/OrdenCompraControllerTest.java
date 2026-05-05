package com.pablo.ordenes.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pablo.ordenes.dto.OrdenCompraRequest;
import com.pablo.ordenes.dto.OrdenCompraResponse;
import com.pablo.ordenes.service.OrdenCompraService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrdenCompraController.class)
class OrdenCompraControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private OrdenCompraService service;

    private OrdenCompraRequest request;
    private OrdenCompraResponse response;

    @BeforeEach
    void setUp() {
        request = new OrdenCompraRequest("Pablo Fuentes", "Perro", "Alimento Senior", 2,
                new BigDecimal("25990"), "CREADA", LocalDate.of(2026, 4, 20));
        response = OrdenCompraResponse.builder()
                .id(1L)
                .cliente("Pablo Fuentes")
                .mascota("Perro")
                .producto("Alimento Senior")
                .cantidad(2)
                .montoTotal(new BigDecimal("25990"))
                .estado("CREADA")
                .fechaOrden(LocalDate.of(2026, 4, 20))
                .build();
    }

    @AfterEach
    void tearDown() {
        request = null;
        response = null;
    }

    @Test
    @DisplayName("Debe retornar una orden con enlaces HATEOAS")
    void debeRetornarOrdenConEnlaces() throws Exception {
        when(service.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/ordenes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.cliente").value("Pablo Fuentes"))
                .andExpect(jsonPath("$._links.self.href").exists())
                .andExpect(jsonPath("$._links.ordenes.href").exists())
                .andExpect(jsonPath("$._links.estado.href").exists());
    }

    @Test
    @DisplayName("Debe crear una orden y retornar enlace self")
    void debeCrearOrdenYRetornarEnlace() throws Exception {
        when(service.crear(request)).thenReturn(response);

        mockMvc.perform(post("/ordenes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$._links.self.href").exists());
    }
}
