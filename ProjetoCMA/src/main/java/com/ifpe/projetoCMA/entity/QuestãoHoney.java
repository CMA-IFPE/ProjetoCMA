package com.ifpe.projetoCMA.entity;

import java.util.Objects;

import com.ifpe.projetoCMA.controller.dto.request.QuestãoHoneyRequest;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class QuestãoHoney {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "qhonney_id")
	private QuestHonney qHonney;

	private int numeroQuestao;
	private Boolean resposta;

	public QuestãoHoney() {
	}

	public QuestãoHoney(QuestãoHoneyRequest honey, QuestHonney questHonney) {
		this.resposta = honey.resposta();
		this.numeroQuestao = honey.numeroQuestao();
		this.qHonney = questHonney;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getNumeroQuestao() {
		return numeroQuestao;
	}

	public void setNumeroQuestao(int numeroQuestao) {
		this.numeroQuestao = numeroQuestao;
	}

	public Boolean getResposta() {
		return resposta;
	}

	public void setResposta(Boolean resposta) {
		this.resposta = resposta;
	}

	@Override
	public int hashCode() {
		return Objects.hash(numeroQuestao);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		QuestãoHoney other = (QuestãoHoney) obj;
		return numeroQuestao == other.numeroQuestao;
	}

	public QuestHonney getqHonney() {
		return qHonney;
	}

	public void setqHonney(QuestHonney qHonney) {
		this.qHonney = qHonney;
	}

}
