package com.academia.academia_api.service;

import com.academia.academia_api.repository.AlunoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import com.academia.academia_api.entity.Aluno;

@Service // Para mostrar ao spring que isso e uma classe que pertence ao Service
public class AlunoService {

    private final AlunoRepository alunoRepository; // Para colocar o alunoRepository no alunoService

    // Para colocar o Repository
    public AlunoService(AlunoRepository alunoRepository){
        this.alunoRepository = alunoRepository;
    }
    
    
    public List<Aluno> listarAlunos(){
        return alunoRepository.findAll();
    };

    // Metodo para Salvar Aluno

    public Aluno salvarAluno(Aluno aluno){
          return alunoRepository.save(aluno);
    }

    // Para busca por id

    public Optional<Aluno> buscarPorId(long id){
          return alunoRepository.findById(id);

    }
    
    //  Atualizar aluno
    // Optional pq pode não ter o aluno com esse id
    public Optional<Aluno> atualizarAluno(long id,Aluno dadosNovos){
           return alunoRepository.findById(id)
           .map(alunoExistente ->{
            alunoExistente.setNome(dadosNovos.getNome());
            alunoExistente.setEmail(dadosNovos.getEmail());
            alunoExistente.setCpf(dadosNovos.getCpf());
            return alunoRepository.save(alunoExistente);
        });
    }

    public boolean excluirAluno(long id){
        if(alunoRepository.findById(id).isPresent()){
            alunoRepository.deleteById(id);
            return true; // Excluído com sucesso
        }
        return false; // Aluno não encontrado
    }
    
    
    
    
}
