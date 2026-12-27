
package com.viamatica.prestamos.service;

import java.time.LocalDate;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.viamatica.prestamos.dto.request.PrestamoRequest;
import com.viamatica.prestamos.dto.response.PrestamoResponse;
import com.viamatica.prestamos.entity.Empleado;
import com.viamatica.prestamos.entity.Equipo;
import com.viamatica.prestamos.entity.Prestamo;
import com.viamatica.prestamos.exception.RecursoNoEncontradoException;
import com.viamatica.prestamos.mapper.PrestamoMapper;
import com.viamatica.prestamos.repository.EmpleadoRepository;
import com.viamatica.prestamos.repository.EquipoRepository;
import com.viamatica.prestamos.repository.PrestamoRepository;
import com.viamatica.prestamos.exception.PrestamoNoValidoException;

@Service
@Transactional
public class PrestamoServiceImpl implements PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final EmpleadoRepository empleadoRepository;
    private final EquipoRepository equipoRepository;
    private final PrestamoMapper prestamoMapper;

    public PrestamoServiceImpl(
            PrestamoRepository prestamoRepository,
            EmpleadoRepository empleadoRepository,
            EquipoRepository equipoRepository,
            PrestamoMapper prestamoMapper) {

        this.prestamoRepository = prestamoRepository;
        this.empleadoRepository = empleadoRepository;
        this.equipoRepository = equipoRepository;
        this.prestamoMapper = prestamoMapper;
    }

    
    
    @Override
    public PrestamoResponse registrar(PrestamoRequest request) {

        Empleado empleado = empleadoRepository.findById(request.getEmpleadoId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el empleado con ID: " + request.getEmpleadoId()));

        Equipo equipo = equipoRepository.findById(request.getEquipoId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el equipo con ID: " + request.getEquipoId()));

        if (!request.getFechaPrevistaDevolucion().isAfter(request.getFechaPrestamo())) {
            throw new PrestamoNoValidoException(
                    "La fecha prevista de devolución debe ser posterior a la fecha del préstamo");
        }

        if (prestamoRepository.existsByEquipoIdAndFechaDevolucionIsNull(equipo.getId())) {
            throw new PrestamoNoValidoException(
                    "El equipo ya tiene un préstamo activo");
        }

        long prestamosActivos = prestamoRepository
                .countByEmpleadoIdAndFechaDevolucionIsNull(empleado.getId());

        if (prestamosActivos >= 3) {
            throw new PrestamoNoValidoException(
                    "El empleado ya alcanzó el máximo de 3 préstamos activos");
        }

        Prestamo prestamo = new Prestamo();
        prestamo.setEmpleado(empleado);
        prestamo.setEquipo(equipo);
        prestamo.setFechaPrestamo(request.getFechaPrestamo());
        prestamo.setFechaPrevistaDevolucion(request.getFechaPrevistaDevolucion());
        prestamo.setFechaDevolucion(null);

        Prestamo prestamoGuardado = prestamoRepository.save(prestamo);

        return prestamoMapper.toResponse(prestamoGuardado);
    }

    
    
    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponse> listarTodos() {

        return prestamoRepository.findAll().stream().map(prestamoMapper::toResponse)
                .toList();
    }
    
    

    @Override
    @Transactional(readOnly = true)
    public PrestamoResponse buscarPorId(Integer id) {

        Prestamo prestamo = buscarPrestamo(id);

        return prestamoMapper.toResponse(prestamo);
    }
    

    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponse> listarPorEmpleado(Integer empleadoId) {

        if (!empleadoRepository.existsById(empleadoId)) {
            throw new RecursoNoEncontradoException(
                    "No se encontró el empleado con ID: " + empleadoId);
        }

        return prestamoRepository.findByEmpleadoId(empleadoId).stream()
                .map(prestamoMapper::toResponse)
                .toList();
    }

    
    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponse> listarActivos() {

        return prestamoRepository.findByFechaDevolucionIsNull().stream()
                .map(prestamoMapper::toResponse).toList();
    }

    
    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponse> listarVencidos() {

        return prestamoRepository
                .findByFechaDevolucionIsNullAndFechaPrevistaDevolucionBefore(LocalDate.now())
                .stream().map(prestamoMapper::toResponse).toList();
    }

    @Override
    public PrestamoResponse registrarDevolucion(Integer id) {

        Prestamo prestamo = buscarPrestamo(id);

        if (prestamo.getFechaDevolucion() != null) {
            throw new PrestamoNoValidoException(
                    "El préstamo ya fue devuelto anteriormente");
        }

        prestamo.setFechaDevolucion(LocalDate.now());

        Prestamo prestamoActualizado = prestamoRepository.save(prestamo);

        return prestamoMapper.toResponse(prestamoActualizado);
    }

    private Prestamo buscarPrestamo(Integer id) {

        return prestamoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el préstamo con ID: " + id));
    }
}
