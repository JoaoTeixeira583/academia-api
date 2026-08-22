package com.academia.academia_api.controller;

import com.academia.academia_api.entity.Aluno;
import com.academia.academia_api.exception.RecursoNaoEncontradoException;
import com.academia.academia_api.service.AlunoService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/alunos")
public class AlunoController {
    
    private final AlunoService alunoservice;


    public AlunoController(AlunoService alunoservice){
        this.alunoservice = alunoservice;
    }
   
    // Para cadastrar um aluno
    @PostMapping
    public ResponseEntity<Aluno> criar(@Valid @RequestBody Aluno aluno){
        Aluno novoAluno = alunoservice.salvarAluno(aluno);
        return ResponseEntity.ok(novoAluno);
    }

    // Para listar os cadastros dos alunos
    @GetMapping
    public ResponseEntity<List<Aluno>> listar(){
        return ResponseEntity.ok(alunoservice.listarAlunos());
    }

     @GetMapping("/{id}")
    public ResponseEntity<Aluno> buscarPorId(@PathVariable Long id) {
        return alunoservice.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar aluno"));
    }

    @PutMapping("/{id}")
      public ResponseEntity<Aluno> atualizar(
        @PathVariable Long id,
        @Valid @RequestBody Aluno aluno) {

       return alunoservice.atualizarAluno(id,aluno)
            .map(ResponseEntity::ok)
            // E quando e optional se usa orElseThrow
            .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao atualizar aluno"));
        }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        if (alunoservice.excluirAluno(id)) {
            return ResponseEntity.noContent().build();
        } 
        // Quando e bolean se usa throw
         throw new RecursoNaoEncontradoException("Erro ao excluir aluno");

    }
}
