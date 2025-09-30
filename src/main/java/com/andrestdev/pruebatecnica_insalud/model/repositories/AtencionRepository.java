package com.andrestdev.pruebatecnica_insalud.model.repositories;

import com.andrestdev.pruebatecnica_insalud.model.DTO.AtencionDto;
import com.andrestdev.pruebatecnica_insalud.model.entities.Atencion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AtencionRepository extends JpaRepository<Atencion, Integer> {


    @Query("SELECT a FROM Atencion a WHERE a.paciente.persona.id = :idPaciente")
    List<Atencion> listarAtencionesPorIdPaciente(@Param("idPaciente") int idPaciente);

    List<Atencion> findByEmpleado_Persona_Id(int id);

    @Query("SELECT a FROM Atencion a")
    Page<Atencion> atencionesPorPagina(Pageable pageable);

    @Query("SELECT a FROM Atencion a WHERE a.paciente.persona.id = :idPaciente")
    Page<Atencion> listarAtencionesPorIdPaciente(
            @Param("idPaciente") int idPaciente,
            Pageable pageable);
}
