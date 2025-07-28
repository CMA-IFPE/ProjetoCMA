package com.ifpe.projetoCMA.entity;

import com.ifpe.projetoCMA.controller.dto.PlataformaDTO;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Plataforma {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nome;
	
	private String descricao;
	
	@ManyToOne
	@JoinColumn(name = "coreodidatica_id")
	private CoreoDidatica coreodidatica;
	
	private Plataforma() {}
	
	private Plataforma(PlataformaDTO dto, CoreoDidatica coreodidatica) {
		this.nome = dto.nome();
		this.descricao = dto.descricao();
		this.coreodidatica = coreodidatica;
	}
	
	public PlataformaDTO toResponse() {
		return new PlataformaDTO(this.nome, this.descricao);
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

	public CoreoDidatica getCoreodidatica() {
		return coreodidatica;
	}

	public void setCoreodidatica(CoreoDidatica coreodidatica) {
		this.coreodidatica = coreodidatica;
	}
	

}
