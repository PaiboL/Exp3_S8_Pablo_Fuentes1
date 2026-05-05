package com.pablo.ordenes.controller;

import com.pablo.ordenes.dto.OrdenCompraRequest;
import com.pablo.ordenes.dto.OrdenCompraResponse;
import com.pablo.ordenes.service.OrdenCompraService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/ordenes")
@RequiredArgsConstructor
@Slf4j
public class OrdenCompraController {

    private final OrdenCompraService service;

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<OrdenCompraResponse>>> listar() {
        List<EntityModel<OrdenCompraResponse>> ordenes = service.listar().stream()
                .map(this::toModel)
                .toList();

        CollectionModel<EntityModel<OrdenCompraResponse>> collection = CollectionModel.of(
                ordenes,
                linkTo(methodOn(OrdenCompraController.class).listar()).withSelfRel(),
                linkTo(methodOn(OrdenCompraController.class).crear(null)).withRel("crear")
        );
        return ResponseEntity.ok(collection);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<OrdenCompraResponse>> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(toModel(service.obtenerPorId(id)));
    }

    @GetMapping("/estado/{id}")
    public ResponseEntity<EntityModel<Map<String, Object>>> obtenerEstado(@PathVariable Long id) {
        Map<String, Object> estado = new LinkedHashMap<>();
        estado.put("id", id);
        estado.put("estado", service.obtenerEstado(id));

        EntityModel<Map<String, Object>> model = EntityModel.of(
                estado,
                linkTo(methodOn(OrdenCompraController.class).obtenerEstado(id)).withSelfRel(),
                linkTo(methodOn(OrdenCompraController.class).obtenerPorId(id)).withRel("orden"),
                linkTo(methodOn(OrdenCompraController.class).listar()).withRel("ordenes")
        );

        return ResponseEntity.ok(model);
    }

    @PostMapping
    public ResponseEntity<EntityModel<OrdenCompraResponse>> crear(@Valid @RequestBody OrdenCompraRequest request) {
        log.debug("Creando orden para cliente {}", request.getCliente());
        OrdenCompraResponse creada = service.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(toModel(creada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<OrdenCompraResponse>> actualizar(@PathVariable Long id, @Valid @RequestBody OrdenCompraRequest request) {
        return ResponseEntity.ok(toModel(service.actualizar(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    private EntityModel<OrdenCompraResponse> toModel(OrdenCompraResponse response) {
        return EntityModel.of(
                response,
                linkTo(methodOn(OrdenCompraController.class).obtenerPorId(response.getId())).withSelfRel(),
                linkTo(methodOn(OrdenCompraController.class).listar()).withRel("ordenes"),
                linkTo(methodOn(OrdenCompraController.class).obtenerEstado(response.getId())).withRel("estado"),
                linkTo(methodOn(OrdenCompraController.class).actualizar(response.getId(), null)).withRel("actualizar"),
                linkTo(methodOn(OrdenCompraController.class).eliminar(response.getId())).withRel("eliminar")
        );
    }
}
