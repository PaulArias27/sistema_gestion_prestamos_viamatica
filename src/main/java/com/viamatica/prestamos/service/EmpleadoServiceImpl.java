package com.viamatica.prestamos.service;

import java.util.List;


import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.viamatica.prestamos.dto.request.EmpleadoRequest;
import com.viamatica.prestamos.dto.response.EmpleadoResponse;
import com.viamatica.prestamos.entity.Empleado;
import com.viamatica.prestamos.mapper.EmpleadoMapper;
import com.viamatica.prestamos.repository.EmpleadoRepository;
import com.viamatica.prestamos.exception.CorreoDuplicadoException;
import com.viamatica.prestamos.exception.RecursoNoEncontradoException;

@Service
@Transactional
public class EmpleadoServiceImpl implements EmpleadoService {
	
	private final EmpleadoRepository empleadoRepository;
	private final EmpleadoMapper empleadoMapper;
	
	public EmpleadoServiceImpl(EmpleadoRepository empleadoRepository,EmpleadoMapper empleadoMapper) {
		this.empleadoRepository = empleadoRepository;
		this.empleadoMapper = empleadoMapper;
	}
	
	@Override
	public EmpleadoResponse guardar(EmpleadoRequest request){
		
		if(empleadoRepository.existsByEmail(request.getEmail())) {
			throw new CorreoDuplicadoException("ya existe un empleado con ese correo: "+
					request.getEmail());
		}
		Empleado empleado = empleadoMapper.toEntity(request);
		Empleado empleadoGuardar = empleadoRepository.save(empleado);
		return empleadoMapper.toResponse(empleadoGuardar);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<EmpleadoResponse> listarTodos(){
		return empleadoRepository.findAll().stream().map(empleadoMapper::toResponse).toList();
	}
	
	@Override
	@Transactional(readOnly = true)
	public EmpleadoResponse buscarPorId(Integer id){
		
		Empleado empleado = empleadoRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException(
                "No se encontró un empleado con id: " + id));
		return empleadoMapper.toResponse(empleado);
	}
	
	@Override
	public EmpleadoResponse actualizar(Integer id, EmpleadoRequest request) {

	    Empleado empleado = empleadoRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException(
                "No se encontró un empleado con id: " + id));
	    
	    if(empleadoRepository.existsByEmail(request.getEmail()) && !empleado.getEmail().equalsIgnoreCase(
	    		request.getEmail())) {
	    	throw new CorreoDuplicadoException(
	    			"el correo electronico ya pertenece a otro empleado");
	    }

	    empleado.setNombre(request.getNombre());
	    empleado.setEmail(request.getEmail());

	    Empleado empleadoActualizado = empleadoRepository.save(empleado);

	    return empleadoMapper.toResponse(empleadoActualizado);
	}
	
	@Override
	public void eliminar(Integer id) {
		Empleado empleado = empleadoRepository.findById(id)
	            .orElseThrow(() -> new RecursoNoEncontradoException(
	                    "No se encontró un empleado con id: " + id));
		
		empleadoRepository.deleteById(id);
	}

}
