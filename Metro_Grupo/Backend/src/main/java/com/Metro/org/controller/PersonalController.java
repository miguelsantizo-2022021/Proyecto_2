package com.Metro.org.controller;

import com.Metro.org.entity.Personal;
import com.Metro.org.service.PersonalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personal")
public class PersonalController {
    private final PersonalService personalService;

    public PersonalController(PersonalService personalService) {
        this.personalService = personalService;
    }

    @GetMapping
    public List<Personal> getAllPersonal() {
        return personalService.getAllPersonal();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Personal> getPersonalById(@PathVariable Integer id) {
        Personal personal = personalService.getPersonalById(id);
        return personal != null ? ResponseEntity.ok(personal) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Object> createPersonal(@Valid @RequestBody Personal personal) {
        try {
            Personal createdPersonal = personalService.savePersonal(personal);
            return new ResponseEntity<>(createdPersonal, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping
    public ResponseEntity<Object> updatePersonal(@Valid @RequestBody Personal personal) {
        try {
            Integer id = personal.getId_personal();
            if (id == null) {
                return ResponseEntity.badRequest().body("Error: El ID del personal es obligatorio.");
            }
            Personal updatedPersonal = personalService.updatePersonal(id, personal);
            return new ResponseEntity<>(updatedPersonal, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletePersonal(@PathVariable Integer id) {
        try {
            personalService.deletePersonal(id);
            return ResponseEntity.ok().body("Personal eliminado correctamente");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}