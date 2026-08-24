package com.academia.academia_api.entity;

import jakarta.persistence.*;
import java.util.List;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(name = "treinos")
public class Treino {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nome;

    private String descricao;

    @ManyToOne //	Define que vários Exercicio apontam para um Aluno
    @JoinColumn(name = "aluno_id", nullable = false) // Nome da coluna FK no banco
    private Aluno aluno;

    
    @OneToMany(mappedBy = "treino", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TreinoExercicio> itens;


    public Treino(){

    }

    public Treino(String nome, String descricao, Aluno aluno){
         this.nome = nome;
         this.descricao = descricao;
         this.aluno = aluno;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

	public List<TreinoExercicio> getItens() {
		return itens;
	}



}
