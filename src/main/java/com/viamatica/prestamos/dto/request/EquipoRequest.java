package com.viamatica.prestamos.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EquipoRequest {
	
	@NotBlank (message = "El codigo del equipo es obligatorio")
	@Size(max = 100, message = "El codigo no puede superar los 100 caracteres")
	private String codigo;
	
	@NotBlank(message = "El nombre del equipo es obligatorio")
	@Size(max = 240, message = "El nombre no superar los 240 caracteres")
	private String nombre;
	
	@NotBlank(message = "El tipo de equipo es obligatorio")
	@Size(max = 100, message = "El tipo no puede superar los 100 caracteres")
	private String tipo;
	
	
	public EquipoRequest () {
		
	}
	public EquipoRequest(String codigo, String nombre, String tipo) {
	this.codigo = codigo;
	this.nombre = nombre;
	this.tipo = tipo;
	}
	
	
	
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	
	
}
