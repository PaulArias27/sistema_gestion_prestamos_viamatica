
package com.viamatica.prestamos.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.viamatica.prestamos.dto.response.PrestamoResponse;
import com.viamatica.prestamos.entity.Prestamo;

@Component
public class PrestamoMapper {

    public PrestamoResponse toResponse(Prestamo prestamo) {

        boolean activo = prestamo.getFechaDevolucion() == null;

        boolean vencido = activo && prestamo.getFechaPrevistaDevolucion().isBefore(LocalDate.now());

        return new PrestamoResponse(
                prestamo.getId(),
                prestamo.getEmpleado().getId(),
                prestamo.getEmpleado().getNombre(),
                prestamo.getEquipo().getId(),
                prestamo.getEquipo().getCodigo(),
                prestamo.getEquipo().getNombre(),
                prestamo.getFechaPrestamo(),
                prestamo.getFechaPrevistaDevolucion(),
                prestamo.getFechaDevolucion(),
                activo,
                vencido
        );
    }
}
