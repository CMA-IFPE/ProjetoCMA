package com.ifpe.projetoCMA.entity;

import java.util.List;
import java.util.stream.Collectors;

import com.ifpe.projetoCMA.controller.dto.MetodoDTO;
import com.ifpe.projetoCMA.controller.dto.MomentoDTO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Momento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "coreodidatica_id")
	private CoreoDidatica coreodidatica;
	
	@OneToMany(mappedBy = "momento", cascade = CascadeType.ALL)
	private List<metodo> metodos;
	
	private int duracao;
	
	private String acaoCognitiva;
	
	private String avaliacao;
	
	private String criterioAvaliacao;
	
	public Momento(){}
	
	public Momento(MomentoDTO dto, CoreoDidatica coreodidatica){
		this.metodos = dto.metodos().stream().map(x -> new metodo(x, this)).collect(Collectors.toList());
		this.duracao = dto.duracao();
		this.acaoCognitiva = dto.acaoCognitiva();
		this.avaliacao = dto.avaliacao();
		this.criterioAvaliacao = dto.criterioAvaliacao();
		this.coreodidatica = coreodidatica;
	}
	
	public MomentoDTO toResponse() {
		List<MetodoDTO> dto = this.metodos.stream().map(x -> x.toResponse()).collect(Collectors.toList());
		
		return new MomentoDTO(dto
				,this.duracao
				,this.acaoCognitiva
				, this.avaliacao,
				this.criterioAvaliacao );
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public List<metodo> getMetodos() {
		return metodos;
	}

	public void setMetodos(List<metodo> metodos) {
		this.metodos = metodos;
	}

	public int getDuracao() {
		return duracao;
	}

	public void setDuracao(int duracao) {
		this.duracao = duracao;
	}

	public String getAcaoCognitiva() {
		return acaoCognitiva;
	}

	public void setAcaoCognitiva(String acaoCognitiva) {
		this.acaoCognitiva = acaoCognitiva;
	}

	public String getAvaliacao() {
		return avaliacao;
	}

	public void setAvaliacao(String avaliacao) {
		this.avaliacao = avaliacao;
	}

	public String getCriterioAvaliacao() {
		return criterioAvaliacao;
	}

	public void setCriterioAvaliacao(String criterioAvaliacao) {
		this.criterioAvaliacao = criterioAvaliacao;
	}

	public CoreoDidatica getCoreodidatica() {
		return coreodidatica;
	}

	public void setCoreodidatica(CoreoDidatica coreodidatica) {
		this.coreodidatica = coreodidatica;
	}
	
	
	
}
