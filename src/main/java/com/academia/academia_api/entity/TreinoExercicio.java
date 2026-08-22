package com.academia.academia_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PositiveOrZero;


@Entity
@Table(name= "TreinoExercicio")
public class TreinoExercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

	@Min(1)
    private int series;

	@Min(1)
    private int repeticoes;

	@PositiveOrZero
    private double carga;

    @ManyToOne // Diz oq aponta para qual tabela para fazer a relação
    @JoinColumn(name = "treino_id",nullable = false) //Falar qual coluna vai ter essa relção
    @JsonIgnore
    private Treino treino;

    @ManyToOne
    @JoinColumn(name = "exercicio_id", nullable = false)
    private Exercicio exercicio;

    public TreinoExercicio(){

    }

    public TreinoExercicio(Integer series, Integer repeticoes,double carga){
        this.series = series;
        this.repeticoes = repeticoes;
        this.carga = carga;
    }

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getSeries() {
		return series;
	}

	public void setSeries(int series) {
		this.series = series;
	}

	public int getRepeticoes() {
		return repeticoes;
	}

	public void setRepeticoes(int repeticoes) {
		this.repeticoes = repeticoes;
	}

	public double getCarga() {
		return carga;
	}

	public void setCarga(double carga) {
		this.carga = carga;
	}

	public Treino getTreino() {
		return treino;
	}

	public void setTreino(Treino treino) {
		this.treino = treino;
	}

	public Exercicio getExercicio() {
		return exercicio;
	}

	public void setExercicio(Exercicio exercicio) {
		this.exercicio = exercicio;
	}


}

