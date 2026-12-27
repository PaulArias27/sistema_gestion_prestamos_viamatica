package com.viamatica.prestamos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.viamatica.prestamos.entity.Equipo;

@Repository
public interface EquipoRepository extends JpaRepository<Equipo, Integer> {
	
	boolean existsByCodigo(String codigo);

}
