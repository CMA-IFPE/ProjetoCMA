package com.ifpe.projetoCMA.entity;

import java.util.Objects;

import com.ifpe.projetoCMA.controller.dto.request.QuestãoVackRequest;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class VackQuestao {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "qvack_id")
	private QuestionarioVack qVack;

	private int numeroQuestao;
	private Boolean A;
	private Boolean B;
	private Boolean C;
	private Boolean D;

	public VackQuestao() {
		this.A = false;
		this.B = false;
		this.C = false;
		this.D = false;
		this.numeroQuestao = 0;
	}

	public VackQuestao(QuestãoVackRequest request, QuestionarioVack vack) {
		this.A = request.A();
		this.B = request.B();
		this.C = request.C();
		this.D = request.D();
		this.numeroQuestao = request.numeroQuestao();
		this.qVack = vack;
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
		VackQuestao other = (VackQuestao) obj;
		return numeroQuestao == other.numeroQuestao;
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

	public Boolean getA() {
		return A;
	}

	public void setA(Boolean a) {
		A = a;
	}

	public Boolean getB() {
		return B;
	}

	public void setB(Boolean b) {
		B = b;
	}

	public Boolean getC() {
		return C;
	}

	public void setC(Boolean c) {
		C = c;
	}

	public Boolean getD() {
		return D;
	}

	public void setD(Boolean d) {
		D = d;
	}

	public QuestionarioVack getqVack() {
		return qVack;
	}

	public void setqVack(QuestionarioVack qVack) {
		this.qVack = qVack;
	}

}
