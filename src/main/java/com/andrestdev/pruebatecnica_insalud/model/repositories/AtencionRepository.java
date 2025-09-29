package com.andrestdev.pruebatecnica_insalud.model.repositories;

import com.andrestdev.pruebatecnica_insalud.model.entities.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AtencionRepository extends JpaRepository<Atencion, Integer> {

    List<Atencion> findByPaciente_Persona_Id(int id);

    List<Atencion> findByEmpleado_Persona_Id(int id);
}
