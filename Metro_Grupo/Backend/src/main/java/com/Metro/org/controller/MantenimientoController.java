package com.Metro.org.controller;

import com.Metro.org.entity.Mantenimiento;
import com.Metro.org.service.MantenimientoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mantenimientos")
@Validated
public class MantenimientoController {

    private final MantenimientoService mantenimientoService;

    public MantenimientoController(MantenimientoService mantenimientoService) {
        this.mantenimientoService = mantenimientoService;
    }

    @GetMapping
    public List<Mantenimiento> getAll() {
        return mantenimientoService.getAllMantenimientos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getById(@PathVariable Integer id) {
        Mantenimiento mantenimiento = mantenimientoService.getMantenimientoById(id);
        if (mantenimiento == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("error: no se encontró registro de mantenimiento con el id " + id);
        }
        return ResponseEntity.ok(mantenimiento);
    }

    @PostMapping
    public ResponseEntity<Object> create(@RequestBody Mantenimiento mantenimiento) {
        if (mantenimiento.getDescripcion() == null || mantenimiento.getDescripcion().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("error: la descripción es obligatoria.");
        }
        Mantenimiento nuevo = mantenimientoService.saveMantenimiento(mantenimiento);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable Integer id, @RequestBody Mantenimiento mantenimiento) {
        Mantenimiento actualizado = mantenimientoService.updateMantenimiento(id, mantenimiento);
        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("error: no se puede editar. el id " + id + " no existe.");
        }
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        if (mantenimientoService.getMantenimientoById(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("error: no existe mantenimiento con el id " + id);
        }
        mantenimientoService.deleteMantenimiento(id);
        return ResponseEntity.ok("mantenimiento eliminado exitosamente");
    }
}