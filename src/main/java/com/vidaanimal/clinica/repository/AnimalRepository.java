package com.vidaanimal.clinica.repository;

import com.vidaanimal.clinica.entity.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Integer> {

    // Buscar animais por nome do dono
    List<Animal> findByNomeDonoContainingIgnoreCase(String nomeDono);

    // Buscar animais por espécie
    List<Animal> findByEspecieContainingIgnoreCase(String especie);
}
