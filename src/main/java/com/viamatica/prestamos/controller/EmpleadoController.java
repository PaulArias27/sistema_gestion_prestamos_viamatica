package com.viamatica.prestamos.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;

import com.viamatica.prestamos.dto.request.EmpleadoRequest;
import com.viamatica.prestamos.dto.response.EmpleadoResponse;
import com.viamatica.prestamos.service.EmpleadoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {
	
	private final EmpleadoService empleadoService;
	
	public EmpleadoController(EmpleadoService empleadoService) {
		this.empleadoService = empleadoService;
	}
	
	@PostMapping
	public ResponseEntity<EmpleadoResponse> guardar(@Valid @RequestBody EmpleadoRequest request){
		EmpleadoResponse respuesta = empleadoService.guardar(request);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
	}
	
	
	@GetMapping
	public ResponseEntity<List<EmpleadoResponse>> listarTodos(){
		
		return ResponseEntity.ok(empleadoService.listarTodos());
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<EmpleadoResponse> buscarPorId(@PathVariable Integer id){
		
		return ResponseEntity.ok(empleadoService.buscarPorId(id));
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<EmpleadoResponse> actualizar( @PathVariable Integer id, @Valid @RequestBody
			EmpleadoRequest request){
		
		EmpleadoResponse respuesta = empleadoService.actualizar(id, request);
		
		return ResponseEntity.ok(respuesta);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Integer id){
		
		empleadoService.eliminar(id);
		return ResponseEntity.noContent().build();
	}
}
