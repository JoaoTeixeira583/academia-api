package com.academia.academia_api.repository;


import com.academia.academia_api.entity.TreinoExercicio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TreinoExercicioRepository extends JpaRepository <TreinoExercicio,Long>{
   
    List<TreinoExercicio> findByTreinoId(long treinoId);
} 