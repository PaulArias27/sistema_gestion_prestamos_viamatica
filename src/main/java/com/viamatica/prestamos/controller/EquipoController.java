package com.viamatica.prestamos.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viamatica.prestamos.dto.request.EquipoRequest;
import com.viamatica.prestamos.dto.response.EquipoResponse;
import com.viamatica.prestamos.service.EquipoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {
	
	private final EquipoService equipoService;
	
	public EquipoController(EquipoService equipoService) {
		this.equipoService = equipoService;
		
	}

	@PostMapping
	public ResponseEntity<EquipoResponse> guardar(
			@Valid @RequestBody EquipoRequest request){
		
		return ResponseEntity.status(HttpStatus.CREATED).body(equipoService.guardar(request));
		
	}
	
	@GetMapping
	public ResponseEntity<List<EquipoResponse>> listarTodos(){
		
		return ResponseEntity.ok(equipoService.listarTodos());
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<EquipoResponse> buscarPorId(@PathVariable Integer id){
		
		return ResponseEntity.ok(equipoService.buscarPorId(id));
	}
	
	
	
	@PutMapping("/{id}")
	public ResponseEntity<EquipoResponse> actualizar(@PathVariable Integer id, @Valid
			@RequestBody EquipoRequest request){
		
		 return ResponseEntity.ok(equipoService.actualizar(id, request));
	}
	
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Integer id){
		
		equipoService.eliminar(id);

        return ResponseEntity.noContent().build();
	}
	
	
}
