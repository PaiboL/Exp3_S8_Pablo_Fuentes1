package com.pablo.ordenes.service.impl;

import com.pablo.ordenes.dto.OrdenCompraRequest;
import com.pablo.ordenes.dto.OrdenCompraResponse;
import com.pablo.ordenes.entity.OrdenCompra;
import com.pablo.ordenes.repository.OrdenCompraRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrdenCompraServiceImplTest {

    @Mock
    private OrdenCompraRepository repository;

    @InjectMocks
    private OrdenCompraServiceImpl service;

    private OrdenCompraRequest request;
    private OrdenCompra entity;

    @BeforeEach
    void setUp() {
        request = new OrdenCompraRequest("Pablo Fuentes", "Perro", "Alimento Senior", 2,
                new BigDecimal("25990"), "CREADA", LocalDate.of(2026, 4, 20));
        entity = OrdenCompra.builder()
                .id(1L)
                .cliente("Pablo Fuentes")
                .mascota("Perro")
                .producto("Alimento Senior")
                .cantidad(2)
                .montoTotal(new BigDecimal("25990"))
                .estado("CREADA")
                .fechaOrden(LocalDate.of(2026, 4, 20))
                .activo(true)
                .build();
    }

    @AfterEach
    void tearDown() {
        request = null;
        entity = null;
    }

    @Test
    @DisplayName("Debe crear una orden desde el servicio")
    void debeCrearOrden() {
        when(repository.save(any(OrdenCompra.class))).thenReturn(entity);

        OrdenCompraResponse response = service.crear(request);

        assertNotNull(response);
        assertEquals("Pablo Fuentes", response.getCliente());
        assertEquals("CREADA", response.getEstado());
        verify(repository, times(1)).save(any(OrdenCompra.class));
    }

    @Test
    @DisplayName("Debe listar ordenes activas desde el servicio")
    void debeListarOrdenesActivas() {
        when(repository.findAllByActivoTrueOrderByIdAsc()).thenReturn(List.of(entity));

        List<OrdenCompraResponse> response = service.listar();

        assertEquals(1, response.size());
        assertEquals("Alimento Senior", response.get(0).getProducto());
        verify(repository, times(1)).findAllByActivoTrueOrderByIdAsc();
    }
}
