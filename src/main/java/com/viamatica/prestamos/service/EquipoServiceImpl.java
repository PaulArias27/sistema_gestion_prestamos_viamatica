package com.viamatica.prestamos.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.viamatica.prestamos.dto.request.EquipoRequest;
import com.viamatica.prestamos.dto.response.EquipoResponse;
import com.viamatica.prestamos.entity.Equipo;
import com.viamatica.prestamos.exception.CodigoEquipoDuplicadoException;
import com.viamatica.prestamos.exception.RecursoNoEncontradoException;
import com.viamatica.prestamos.mapper.EquipoMapper;
import com.viamatica.prestamos.repository.EquipoRepository;

@Service
@Transactional
public class EquipoServiceImpl implements EquipoService{
	
	private final EquipoRepository equipoRepository;
	private final EquipoMapper equipoMapper;
	
	public EquipoServiceImpl(EquipoRepository equipoRepository, EquipoMapper equipoMapper) {
		
		this.equipoRepository =equipoRepository;
		this.equipoMapper = equipoMapper;
		
	}
	
	@Override
	public EquipoResponse guardar(EquipoRequest request) {
		
		if(equipoRepository.existsByCodigo(request.getCodigo())) {
			throw new CodigoEquipoDuplicadoException(
					"Ya existe un equipo resgistrado con el codigo: " + request.getCodigo());
			
		}
		
		Equipo equipo = equipoMapper.toEntity(request);
		Equipo equipoGuardado = equipoRepository.save(equipo);
		return equipoMapper.toResponse(equipoGuardado);
	}
	
	
	@Override
	@Transactional(readOnly =true)
	public List<EquipoResponse> listarTodos(){
		
		return equipoRepository.findAll().stream().map(equipoMapper::toResponse).toList();
		
	}
	
	
	@Override
	@Transactional(readOnly = true)
	public EquipoResponse buscarPorId(Integer id) {
		
		Equipo equipo = equipoRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException(
				"No se encontro el equipo con id: " + id));
		
		return equipoMapper.toResponse(equipo);
	}
	
	
	@Override
	public EquipoResponse actualizar(Integer id, EquipoRequest request) {
		
		Equipo equipo = equipoRepository.findById(id).orElseThrow(() -> new  RecursoNoEncontradoException(
				"No se encontro el equipo con id: " + id));
		
		boolean codigoDuplicado = equipoRepository.existsByCodigo(request.getCodigo())
				&& !equipo.getCodigo().equalsIgnoreCase(request.getCodigo());
				
		if(codigoDuplicado) {
			throw new CodigoEquipoDuplicadoException(
					"Ya existe un equipo resgistrado con el codigo: " + request.getCodigo());
		}
		
		equipo.setCodigo(request.getCodigo());
		equipo.setNombre(request.getNombre());
		equipo.setTipo(request.getTipo());
		
		Equipo equipoActualizado = equipoRepository.save(equipo);
		
		return equipoMapper.toResponse(equipoActualizado);
	}
	
	@Override
	public void eliminar(Integer id) {
		
		Equipo equipo = equipoRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException(
				"No se encontro el equipo con id: " + id));
		
		equipoRepository.delete(equipo);
	}

}
