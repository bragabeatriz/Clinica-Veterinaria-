package com.vidaanimal.clinica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vidaanimal.clinica.entity.Consulta;
import com.vidaanimal.clinica.service.ConsultaService;

@RestController
@RequestMapping(value = "/consultas")
public class ConsultaController {

    @Autowired
    private ConsultaService service;

    // Buscar todas as consultas
    @GetMapping
    public ResponseEntity<List<Consulta>> procurarTodas() {
        List<Consulta> listaDeConsultas = service.listarTodas();
        return ResponseEntity.status(HttpStatus.OK).body(listaDeConsultas);
    }

    // Buscar consulta por ID
    @GetMapping(value = "/{id}")
    public ResponseEntity<Consulta> procurarPorId(@PathVariable Integer id) {
        Consulta response = service.buscarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    

@PostMapping
public ResponseEntity<Consulta> adicionarConsulta(@RequestBody Consulta consulta) {
    Consulta response = service.criar(consulta);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
}


    // Excluir consulta
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> excluirConsulta(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
