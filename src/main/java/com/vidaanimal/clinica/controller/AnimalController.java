package com.vidaanimal.clinica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vidaanimal.clinica.entity.Animal;
import com.vidaanimal.clinica.service.AnimalService;

@RestController
@RequestMapping(value = "/animais")
public class AnimalController {

    @Autowired
    private AnimalService service;

    // Buscar todos os animais
    @GetMapping
    public ResponseEntity<List<Animal>> procurarTodos() {
        List<Animal> listaDeAnimais = service.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(listaDeAnimais);
    }

    // Buscar animal por ID
    @GetMapping(value = "/{id}")
    public ResponseEntity<Animal> procurarPorId(@PathVariable Integer id) {
        Animal response = service.buscarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // Adicionar novo animal
    @PostMapping
    public ResponseEntity<Animal> adicionarAnimal(@RequestBody Animal animal) {
        Animal response = service.criar(animal);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }



    // Excluir animal
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> excluirAnimal(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
