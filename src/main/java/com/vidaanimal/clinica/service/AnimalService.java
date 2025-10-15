package com.vidaanimal.clinica.service;

import com.vidaanimal.clinica.entity.Animal;
import com.vidaanimal.clinica.exception.naoencontradoException;
import com.vidaanimal.clinica.repository.AnimalRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    @Autowired
    private AnimalRepository repository;

    public List<Animal> listarTodos() {
        return repository.findAll();
    }

    public Animal buscarPorId(Integer id) {
        return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Animal não encontrado!"));
    }

    public Animal criar(Animal animal) {
        return repository.save(animal); // ✅ Retorna o objeto criado
    }

    public Animal atualizar(Integer id, Animal dados) {
        Animal animal = buscarPorId(id);
        animal.setNome(dados.getNome());
        animal.setEspecie(dados.getEspecie());
        animal.setRaca(dados.getRaca());
        animal.setIdade(dados.getIdade());
        animal.setNomeDono(dados.getNomeDono());
        return repository.save(animal);
    }

    public void excluir(Integer id) {
        repository.deleteById(id);
    }
}
