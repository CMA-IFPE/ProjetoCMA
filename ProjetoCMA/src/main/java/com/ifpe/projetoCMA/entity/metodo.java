package com.ifpe.projetoCMA.entity;

import com.ifpe.projetoCMA.controller.dto.MetodoDTO;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class metodo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nome;
	
	private String descricao;
	
	@ManyToOne
	@JoinColumn(name = "momento_id")
	private Momento momento;
	
	private metodo() {}
	
	private metodo(MetodoDTO dto, Momento momento) {
		this.nome = dto.nome();
		this.descricao = dto.descricao();
		this.momento = momento;
	}
	
	public MetodoDTO toResponse() {
		return new MetodoDTO(this.nome, this.descricao);
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Momento getMomento() {
		return momento;
	}

	public void setMomento(Momento momento) {
		this.momento = momento;
	}

}
