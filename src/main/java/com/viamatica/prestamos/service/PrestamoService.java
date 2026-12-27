
package com.viamatica.prestamos.service;

import java.util.List;

import com.viamatica.prestamos.dto.request.PrestamoRequest;
import com.viamatica.prestamos.dto.response.PrestamoResponse;

public interface PrestamoService {

    PrestamoResponse registrar(PrestamoRequest request);

    List<PrestamoResponse> listarTodos();

    PrestamoResponse buscarPorId(Integer id);

    List<PrestamoResponse> listarPorEmpleado(Integer empleadoId);

    List<PrestamoResponse> listarActivos();

    List<PrestamoResponse> listarVencidos();

    PrestamoResponse registrarDevolucion(Integer id);
}
