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
public class QuestãoVack {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "questionario_id")
	private QuestVack questionario;
	
	private int numeroQuestao;
	private Boolean A;
	private Boolean B;
	private Boolean C;
	private Boolean D;
	
	
	public QuestãoVack() {
		this.A = false;
		this.B = false;
		this.C = false;
		this.D = false;
		this.numeroQuestao = 0;
	}
	public QuestãoVack(QuestãoVackRequest request, QuestVack vack) {
		this.A = request.A();
		this.B = request.B();
		this.C = request.C();
		this.D = request.D();
		this.numeroQuestao = request.numeroQuestao();
		this.questionario = vack;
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
		QuestãoVack other = (QuestãoVack) obj;
		return numeroQuestao == other.numeroQuestao;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public QuestVack getQuestionario() {
		return questionario;
	}
	public void setQuestionario(QuestVack questionario) {
		this.questionario = questionario;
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
	
	
}
