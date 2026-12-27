
package com.viamatica.prestamos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.viamatica.prestamos.entity.Prestamo;

@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Integer> {

    boolean existsByEquipoIdAndFechaDevolucionIsNull(Integer equipoId);

    long countByEmpleadoIdAndFechaDevolucionIsNull(Integer empleadoId);

    List<Prestamo> findByEmpleadoId(Integer empleadoId);

    List<Prestamo> findByFechaDevolucionIsNull();

    List<Prestamo> findByFechaDevolucionIsNullAndFechaPrevistaDevolucionBefore(
            java.time.LocalDate fecha
    );
}
