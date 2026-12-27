
package com.viamatica.prestamos.dto.response;

import java.time.LocalDate;

public class PrestamoResponse {

    private Integer id;
    private Integer empleadoId;
    private String nombreEmpleado;
    private Integer equipoId;
    private String codigoEquipo;
    private String nombreEquipo;
    private LocalDate fechaPrestamo;
    private LocalDate fechaPrevistaDevolucion;
    private LocalDate fechaDevolucion;
    private boolean activo;
    private boolean vencido;

    
    public PrestamoResponse() {
    	
    }

    
    public PrestamoResponse(
    		
            Integer id,
            Integer empleadoId,
            String nombreEmpleado,
            Integer equipoId,
            String codigoEquipo,
            String nombreEquipo,
            LocalDate fechaPrestamo,
            LocalDate fechaPrevistaDevolucion,
            LocalDate fechaDevolucion,
            boolean activo,
            boolean vencido) {

	        this.id = id;
	        this.empleadoId = empleadoId;
	        this.nombreEmpleado = nombreEmpleado;
	        this.equipoId = equipoId;
	        this.codigoEquipo = codigoEquipo;
	        this.nombreEquipo = nombreEquipo;
	        this.fechaPrestamo = fechaPrestamo;
	        this.fechaPrevistaDevolucion = fechaPrevistaDevolucion;
	        this.fechaDevolucion = fechaDevolucion;
	        this.activo = activo;
	        this.vencido = vencido;
    }

    
    
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(Integer empleadoId) {
        this.empleadoId = empleadoId;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public Integer getEquipoId() {
        return equipoId;
    }

    public void setEquipoId(Integer equipoId) {
        this.equipoId = equipoId;
    }

    public String getCodigoEquipo() {
        return codigoEquipo;
    }

    public void setCodigoEquipo(String codigoEquipo) {
        this.codigoEquipo = codigoEquipo;
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaPrevistaDevolucion() {
        return fechaPrevistaDevolucion;
    }

    public void setFechaPrevistaDevolucion(LocalDate fechaPrevistaDevolucion) {
        this.fechaPrevistaDevolucion = fechaPrevistaDevolucion;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public boolean isVencido() {
        return vencido;
    }

    public void setVencido(boolean vencido) {
        this.vencido = vencido;
    }
}
