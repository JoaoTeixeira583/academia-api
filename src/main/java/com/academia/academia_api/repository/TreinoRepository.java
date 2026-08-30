package com.academia.academia_api.repository;

import com.academia.academia_api.entity.Treino;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TreinoRepository extends JpaRepository<Treino,Long> {
     List<Treino> findByAlunoId(Long alunoId);
} 
