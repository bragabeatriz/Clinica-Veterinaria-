package com.vidaanimal.clinica.service;

import com.vidaanimal.clinica.entity.Animal;
import com.vidaanimal.clinica.entity.Consulta;
import com.vidaanimal.clinica.exception.naoencontradoException;
import com.vidaanimal.clinica.repository.AnimalRepository;
import com.vidaanimal.clinica.repository.ConsultaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepo = null;
    private final AnimalRepository animalRepo = null;

        @Autowired
        private ConsultaRepository repository;

        public List<Consulta> listarTodas() {
            return repository.findAll();
        }

        public Consulta buscarPorId(Integer id) {
            return repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Consulta não encontrada!"));
        }

        public Consulta criar(Consulta consulta) {
            return repository.save(consulta); // ✅ Retorna a entidade salva
        }

        public Consulta atualizar(Integer id, Consulta dados) {
            Consulta consulta = buscarPorId(id);
            consulta.setData(dados.getData());
            consulta.setDescricao(dados.getDescricao());
            consulta.setAnimal(dados.getAnimal());
            return repository.save(consulta);
        }

        public void excluir(Integer id) {
            repository.deleteById(id);
        }
    }
