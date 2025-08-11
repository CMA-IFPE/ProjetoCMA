package com.ifpe.projetoCMA.entity;

import java.util.Objects;

import com.ifpe.projetoCMA.controller.dto.response.QuestionarioResponse;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_questionario")
public class Questionario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@OneToOne(mappedBy = "questionario", cascade = CascadeType.ALL,  orphanRemoval = true )
	private QuestionarioHonney questHonney;
	
	@OneToOne(mappedBy = "questionario", cascade = CascadeType.ALL,  orphanRemoval = true )
	private QuestionarioVack vack;
	
	@OneToOne
	@JoinColumn(name = "autor_id")
	private Usuario autor;

	public Questionario() {
		super();
		
	}
	public Questionario(Usuario autor) {
		super();
		this.vack = new QuestionarioVack(this);
		this.questHonney = new QuestionarioHonney(this);
		this.autor = autor;
	}
	
	public QuestionarioResponse toResponse() {
		return new QuestionarioResponse(id, vack.toVackResponse() , questHonney.toHonneyResponse());
		
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public QuestionarioHonney getQuestHonney() {
		return questHonney;
	}

	public void setQuestHonney(QuestionarioHonney questHonney) {
		this.questHonney = questHonney;
	}

	public QuestionarioVack getVack() {
		return vack;
	}

	public void setVack(QuestionarioVack vack) {
		this.vack = vack;
	}

	public Usuario getAutor() {
		return autor;
	}

	public void setAutor(Usuario autor) {
		this.autor = autor;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Questionario other = (Questionario) obj;
		return id == other.id;
	}
	
	
}
