
package com.viamatica.prestamos.exception;

import java.time.LocalDateTime;


import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    @ExceptionHandler(CorreoDuplicadoException.class)
    public ResponseEntity<Map<String, Object>> manejarCorreoDuplicado(
            CorreoDuplicadoException excepcion) {

        Map<String, Object> respuesta = new LinkedHashMap<>();

        respuesta.put("fecha", LocalDateTime.now());
        respuesta.put("estado", HttpStatus.CONFLICT.value());
        respuesta.put("error", "Conflicto");
        respuesta.put("mensaje", excepcion.getMessage());

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(respuesta);
    }
    

	@ExceptionHandler(RecursoNoEncontradoException.class)
	public ResponseEntity<Map<String, Object>> manejarRecursoNoEncontrado(
	        RecursoNoEncontradoException excepcion) {
	
	    Map<String, Object> respuesta = new LinkedHashMap<>();
	
	    respuesta.put("fecha", LocalDateTime.now());
	    respuesta.put("estado", HttpStatus.NOT_FOUND.value());
	    respuesta.put("error", "Recurso no encontrado");
	    respuesta.put("mensaje", excepcion.getMessage());
	
	    return ResponseEntity
	            .status(HttpStatus.NOT_FOUND)
	            .body(respuesta);
	}
	
	@ExceptionHandler(CodigoEquipoDuplicadoException.class)
	public ResponseEntity<Map<String, Object>> manejarCodigoEquipoDuplicado(
			CodigoEquipoDuplicadoException ex){
		
		Map<String, Object> respuesta = new LinkedHashMap<>();
		
		respuesta.put("fecha", LocalDateTime.now());
		respuesta.put("estado", HttpStatus.CONFLICT.value());
		respuesta.put("error", "Conflicto");
		respuesta.put("mensaje", ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.CONFLICT).body(respuesta);
	}

	

	@ExceptionHandler(PrestamoNoValidoException.class)
	public ResponseEntity<Map<String, Object>> manejarPrestamoNoValido(
	        PrestamoNoValidoException ex) {
	
	    Map<String, Object> respuesta = new LinkedHashMap<>();
	
	    respuesta.put("fecha", LocalDateTime.now());
	    respuesta.put("estado", HttpStatus.BAD_REQUEST.value());
	    respuesta.put("error", "Solicitud incorrecta");
	    respuesta.put("mensaje", ex.getMessage());
	
	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
	}

}
