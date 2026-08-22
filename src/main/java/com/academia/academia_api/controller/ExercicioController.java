package com.academia.academia_api.controller;

import com.academia.academia_api.entity.Exercicio;
import com.academia.academia_api.exception.RecursoNaoEncontradoException;
import com.academia.academia_api.repository.ExercicioRepository;


import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exercicios")
public class ExercicioController {

    private final ExercicioRepository repository;

    public ExercicioController(ExercicioRepository repository){
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Exercicio> criar(
        @Valid @RequestBody Exercicio exercicio){
            Exercicio novExercicio = repository.save(exercicio);
            return ResponseEntity.ok(novExercicio);
        }

    @GetMapping
    public ResponseEntity<List<Exercicio>> listar(){
        return ResponseEntity.ok(repository.findAll());
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<Exercicio> buscarPorId(
            @PathVariable Long id) {

        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Exercício não encontrado"));
    }

     @PutMapping("/{id}")
           public ResponseEntity<Exercicio> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Exercicio exercicio) {

        return repository.findById(id)
                .map(exercicioExistente -> {

                    exercicioExistente.setNome(exercicio.getNome());
                    exercicioExistente.setDescricao(exercicio.getDescricao());
                    exercicioExistente.setGrupoMuscular(exercicio.getGrupoMuscular());

                    Exercicio atualizado =
                            repository.save(exercicioExistente);

                    return ResponseEntity.ok(atualizado);
                })
                .orElseThrow(() -> new RecursoNaoEncontradoException("Exercício não encontrado"));
    }

        @DeleteMapping("/{id}")
         public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Exercício não encontrado");
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
    
    
}