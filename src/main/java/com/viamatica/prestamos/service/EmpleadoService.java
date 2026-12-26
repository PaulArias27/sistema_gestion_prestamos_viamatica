
package com.viamatica.prestamos.service;

import java.util.List;

import com.viamatica.prestamos.dto.request.EmpleadoRequest;
import com.viamatica.prestamos.dto.response.EmpleadoResponse;

public interface EmpleadoService {

    EmpleadoResponse guardar(EmpleadoRequest request);
    List<EmpleadoResponse> listarTodos();
    EmpleadoResponse buscarPorId(Integer id);
    EmpleadoResponse actualizar(Integer id, EmpleadoRequest request);
    void eliminar(Integer id);
}
