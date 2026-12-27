
package com.viamatica.prestamos.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viamatica.prestamos.dto.request.PrestamoRequest;
import com.viamatica.prestamos.dto.response.PrestamoResponse;
import com.viamatica.prestamos.service.PrestamoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    
    
    @PostMapping
    public ResponseEntity<PrestamoResponse> registrar(
            @Valid @RequestBody PrestamoRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(prestamoService.registrar(request));
    }

    
    @GetMapping
    public ResponseEntity<List<PrestamoResponse>> listarTodos() {

        return ResponseEntity.ok(prestamoService.listarTodos());
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<PrestamoResponse> buscarPorId(@PathVariable Integer id) {

        return ResponseEntity.ok(prestamoService.buscarPorId(id));
    }

    
    @GetMapping("/empleado/{empleadoId}")
    public ResponseEntity<List<PrestamoResponse>> listarPorEmpleado(
            @PathVariable Integer empleadoId) {

        return ResponseEntity.ok(prestamoService.listarPorEmpleado(empleadoId));
    }

    
    @GetMapping("/activos")
    public ResponseEntity<List<PrestamoResponse>> listarActivos() {

        return ResponseEntity.ok(prestamoService.listarActivos());
    }

    
    @GetMapping("/vencidos")
    public ResponseEntity<List<PrestamoResponse>> listarVencidos() {

        return ResponseEntity.ok(prestamoService.listarVencidos());
    }

    
    @PutMapping("/{id}/devolucion")
    public ResponseEntity<PrestamoResponse> registrarDevolucion(
            @PathVariable Integer id) {

        return ResponseEntity.ok(prestamoService.registrarDevolucion(id));
    }
}
