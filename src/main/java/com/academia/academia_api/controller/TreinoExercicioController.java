package com.academia.academia_api.controller;

import com.academia.academia_api.repository.TreinoExercicioRepository;
import com.academia.academia_api.repository.TreinoRepository;

import jakarta.validation.Valid;

import com.academia.academia_api.repository.ExercicioRepository;

import com.academia.academia_api.entity.Treino;
import com.academia.academia_api.entity.Exercicio;
import com.academia.academia_api.entity.TreinoExercicio;
import com.academia.academia_api.exception.DadosInconsistentesException;
import com.academia.academia_api.exception.RecursoNaoEncontradoException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/treinos")
public class TreinoExercicioController {
    
    private final TreinoExercicioRepository treinoExercicioRepository;
    private final TreinoRepository treinoRepository;
    private final ExercicioRepository exercicioRepository;

    public TreinoExercicioController(TreinoExercicioRepository treinoExercicioRepository,
        TreinoRepository treinoRepository,ExercicioRepository exercicioRepository){
            this.treinoExercicioRepository = treinoExercicioRepository;
            this.treinoRepository = treinoRepository;
            this.exercicioRepository= exercicioRepository;
    }

    @PostMapping("/{treinoid}/exercicios/{exercicioid}")
    public ResponseEntity<TreinoExercicio> criar(
        @PathVariable Long treinoid, 
        @PathVariable Long exercicioid,
        @Valid @RequestBody TreinoExercicio dados){
	
        Treino treino = treinoRepository.findById(treinoid).orElse(null);
        if(treino == null){
            throw new RecursoNaoEncontradoException("Treino não encontrado");
        }
        Exercicio exercicio = exercicioRepository.findById(exercicioid).orElse(null);
        if(exercicio == null){
            throw new RecursoNaoEncontradoException("Exercício não encontrado");
        }
        dados.setTreino(treino);
        dados.setExercicio(exercicio);

        TreinoExercicio salvo = treinoExercicioRepository.save(dados);

        return ResponseEntity.ok(salvo);

    }

    @GetMapping("/{treinoid}/exercicios")
    public ResponseEntity<List<TreinoExercicio>>listarExercicios(@PathVariable long treinoid){
       List<TreinoExercicio> lista = treinoExercicioRepository.findByTreinoId(treinoid);

       return ResponseEntity.ok(lista);
    }

    @DeleteMapping("/{treinoid}/exercicios/{itemId}")
    public ResponseEntity<Void>removerExercicio(
        @PathVariable long treinoid,
        @PathVariable long itemId
     ){ 

       if(!treinoExercicioRepository.existsById(itemId)){
         throw new RecursoNaoEncontradoException("Exercício do treino não encontrado");
       }
       treinoExercicioRepository.deleteById(itemId);
       return ResponseEntity.noContent().build();
    }

    @PutMapping("/{treinoid}/exercicios/{itemId}")
    public ResponseEntity<TreinoExercicio>atualizarTreino(
        @PathVariable long treinoid,
        @PathVariable long itemId,
        @Valid @RequestBody TreinoExercicio dados
    ){
        if(!treinoExercicioRepository.existsById(itemId)){
          throw new RecursoNaoEncontradoException("Exercício do treino não encontrado");
       }
         TreinoExercicio existente = treinoExercicioRepository.findById(itemId).orElse(null);
         if(existente.getTreino().getId() != treinoid){
             throw new DadosInconsistentesException("O exercício informado não pertence a este treino");
         }
         
         existente.setSeries(dados.getSeries());
         existente.setRepeticoes(dados.getRepeticoes());
         existente.setCarga(dados.getCarga());

         TreinoExercicio atualizadTreinoExercicio = treinoExercicioRepository.save(existente);
         return ResponseEntity.ok(atualizadTreinoExercicio);
    }
       
    }
    

