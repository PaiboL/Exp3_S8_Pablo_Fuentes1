package com.pablo.citas.controller;

import com.pablo.citas.dto.CitaMedicaRequest;
import com.pablo.citas.dto.CitaMedicaResponse;
import com.pablo.citas.service.CitaMedicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/citas")
@RequiredArgsConstructor
@Slf4j
public class CitaMedicaController {

    private final CitaMedicaService service;

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<CitaMedicaResponse>>> listar() {
        List<EntityModel<CitaMedicaResponse>> citas = service.listar().stream()
                .map(this::toModel)
                .toList();

        CollectionModel<EntityModel<CitaMedicaResponse>> collection = CollectionModel.of(
                citas,
                linkTo(methodOn(CitaMedicaController.class).listar()).withSelfRel(),
                linkTo(methodOn(CitaMedicaController.class).crear(null)).withRel("crear")
        );
        return ResponseEntity.ok(collection);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<CitaMedicaResponse>> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(toModel(service.obtenerPorId(id)));
    }

    @GetMapping("/disponibilidad")
    public ResponseEntity<EntityModel<Map<String, Object>>> disponibilidad(@RequestParam String especialidad, @RequestParam LocalDate fecha) {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("especialidad", especialidad);
        payload.put("fecha", fecha);
        payload.put("horariosDisponibles", service.disponibilidad(especialidad, fecha));

        EntityModel<Map<String, Object>> model = EntityModel.of(
                payload,
                linkTo(methodOn(CitaMedicaController.class).disponibilidad(especialidad, fecha)).withSelfRel(),
                linkTo(methodOn(CitaMedicaController.class).listar()).withRel("citas")
        );
        return ResponseEntity.ok(model);
    }

    @PostMapping
    public ResponseEntity<EntityModel<CitaMedicaResponse>> crear(@Valid @RequestBody CitaMedicaRequest request) {
        log.debug("Programando cita para paciente {}", request.getPaciente());
        CitaMedicaResponse creada = service.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(toModel(creada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<CitaMedicaResponse>> actualizar(@PathVariable Long id, @Valid @RequestBody CitaMedicaRequest request) {
        return ResponseEntity.ok(toModel(service.actualizar(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    private EntityModel<CitaMedicaResponse> toModel(CitaMedicaResponse response) {
        return EntityModel.of(
                response,
                linkTo(methodOn(CitaMedicaController.class).obtenerPorId(response.getId())).withSelfRel(),
                linkTo(methodOn(CitaMedicaController.class).listar()).withRel("citas"),
                linkTo(methodOn(CitaMedicaController.class).disponibilidad(response.getEspecialidad(), response.getFecha())).withRel("disponibilidad"),
                linkTo(methodOn(CitaMedicaController.class).actualizar(response.getId(), null)).withRel("actualizar"),
                linkTo(methodOn(CitaMedicaController.class).eliminar(response.getId())).withRel("eliminar")
        );
    }
}
