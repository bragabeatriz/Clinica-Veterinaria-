package com.vidaanimal.clinica.repository;

import com.vidaanimal.clinica.entity.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Integer> {

    // Buscar consultas de um animal específico
    List<Consulta> findByAnimalId(Integer animalId);

    // Buscar consultas por diagnóstico (opcional)
    List<Consulta> findByDiagnosticoContainingIgnoreCase(String diagnostico);
}

