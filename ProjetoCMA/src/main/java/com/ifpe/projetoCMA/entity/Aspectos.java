package com.ifpe.projetoCMA.entity;

import com.ifpe.projetoCMA.controller.dto.AspectosDTO;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Aspectos {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nome;
	
	private String descricao;
	
	private Boolean positivo;
	
	@ManyToOne
	@JoinColumn(name = "coreodidatica_id")
	private CoreoDidatica coreodidatica;
	
	
	private Aspectos() {}
	
	private Aspectos(AspectosDTO dto,  CoreoDidatica coreodidatica) {
		this.nome = dto.nome();
		this.descricao = dto.descricao();
		this.coreodidatica = coreodidatica;
	}
	
	public AspectosDTO toResponse() {
		return new AspectosDTO(this.nome, this.descricao, this.positivo);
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

	public Boolean getPositivo() {
		return positivo;
	}

	public void setPositivo(Boolean positivo) {
		this.positivo = positivo;
	}

	public CoreoDidatica getCoreodidatica() {
		return coreodidatica;
	}

	public void setCoreodidatica(CoreoDidatica coreodidatica) {
		this.coreodidatica = coreodidatica;
	}
	

}
