package com.andrestdev.pruebatecnica_insalud.model.repositories;

import com.andrestdev.pruebatecnica_insalud.model.entities.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Integer> {
}
