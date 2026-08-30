package com.academia.academia_api.controller;

import com.academia.academia_api.entity.Aluno;
import com.academia.academia_api.entity.Treino;
import com.academia.academia_api.exception.RecursoNaoEncontradoException;
import com.academia.academia_api.repository.AlunoRepository;
import com.academia.academia_api.repository.TreinoRepository;
import com.academia.academia_api.exception.RequisicaoInvalidaException;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/treinos")
public class TreinoController {

    private final TreinoRepository treinoRepository;
    private final AlunoRepository alunoRepository;

    public TreinoController(TreinoRepository treinoRepository, AlunoRepository alunoRepository){
        this.treinoRepository = treinoRepository;
        this.alunoRepository = alunoRepository;
    }

  
    @PostMapping
    public ResponseEntity<Treino> criar(
        @Valid @RequestBody Treino treino){
            if(treino.getAluno() == null || treino.getAluno().getId() == null){
                throw new RequisicaoInvalidaException("É necessário informar o aluno para criar o treino");
            }
            Long alunoId = treino.getAluno().getId();

            Aluno aluno = alunoRepository.findById(alunoId).orElse(null);

            if(aluno == null){
                throw new RecursoNaoEncontradoException("Aluno não encontrado");
            }

            treino.setAluno(aluno);

            Treino novoTreino = treinoRepository.save(treino);

            return ResponseEntity.ok(novoTreino);
        }
    
        @GetMapping
        public ResponseEntity<List<Treino>> listar(){
            return ResponseEntity.ok(treinoRepository.findAll());
        }

        @GetMapping("/{id}")
        public ResponseEntity<Treino> buscarId(@PathVariable long id){

            return treinoRepository.findById(id)
                  .map(ResponseEntity::ok)
                   .orElseThrow(() -> new RecursoNaoEncontradoException("Treino não encontrado"));
        }

        @GetMapping("/aluno/{alunoId}")
          public ResponseEntity<List<Treino>> listarPorAluno(@PathVariable Long alunoId){
            return ResponseEntity.ok(treinoRepository.findByAlunoId(alunoId));
          }
        
          @PutMapping("/{id}")
            public ResponseEntity<Treino> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Treino treino) {

              return treinoRepository.findById(id)
                 .map(treinoExistente -> {

                    treinoExistente.setNome(treino.getNome());
                    treinoExistente.setDescricao(treino.getDescricao());

                    if (treino.getAluno() != null &&
                            treino.getAluno().getId() != null) {

                        alunoRepository.findById(
                                treino.getAluno().getId()
                        ).ifPresent(treinoExistente::setAluno);
                    }

                    Treino atualizado =
                            treinoRepository.save(treinoExistente);

                    return ResponseEntity.ok(atualizado);
                })
                .orElseThrow(() -> new RecursoNaoEncontradoException("Treino não encontrado"));
    }
    
            @DeleteMapping("/{id}")
            public ResponseEntity<Void> excluir(
                @PathVariable Long id
            ){
                if(!treinoRepository.existsById(id)){
                    throw new RecursoNaoEncontradoException("Treino não encontrado");
                }

                treinoRepository.deleteById(id);

                return ResponseEntity.noContent().build();
            }
}
