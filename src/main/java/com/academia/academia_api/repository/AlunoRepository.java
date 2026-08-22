package com.academia.academia_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academia.academia_api.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}
