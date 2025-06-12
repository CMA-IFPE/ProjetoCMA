package com.ifpe.projetoCMA.entity;

import java.util.LinkedHashSet;
import java.util.Set;

import com.ifpe.projetoCMA.controller.dto.request.QuestãoVackRequest;
import com.ifpe.projetoCMA.controller.dto.request.VackRequest;
import com.ifpe.projetoCMA.controller.dto.response.VackResponse;
import com.ifpe.projetoCMA.exception.resposta422.operacaoNaoPermitidaException;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_questvack")
public class QuestVack {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private int visuak;
	private int auditivo;
	private int cinestesico;
	private int leituraEscrita;
	private boolean respondido;

	
	@OneToMany(mappedBy = "qVack", orphanRemoval = true, cascade = CascadeType.ALL)
	Set<QuestãoVack> questoes;
	
	
	@OneToOne
	@JoinColumn(name = "questionario_id")
	private Questionario questionario;

	public QuestVack() {
		super();
		this.questoes = new LinkedHashSet<QuestãoVack>();

	};

	public QuestVack(Questionario questionario) {
		super();
		this.questionario = questionario;
		this.questoes = new LinkedHashSet<QuestãoVack>();
		this.respondido = false;

	}

	public QuestVack(VackRequest vack, Questionario questionario) {
		this.preecher(vack);
		this.questionario = questionario;
		this.questoes = new LinkedHashSet<QuestãoVack>();

	}

	public void preecher(VackRequest vack) {
		this.auditivo = vack.auditivo();
		this.cinestesico = vack.cinestesico();
		this.visuak = vack.visuak();
		this.leituraEscrita = vack.leituraEscrita();
		this.respondido = true;

	
	}
	
	public void addQuestao(QuestãoVackRequest vack) {
		if(vack.numeroQuestao() >16 || vack.numeroQuestao() <1) throw new operacaoNaoPermitidaException("O numero de questão deve estar entre 1 e 16");
		if(vack.A() == null|| vack.B() == null || vack.C() == null || vack.D() == null)  throw new operacaoNaoPermitidaException("Algumas das letras da questões " + vack.numeroQuestao() +" estão nulas.");

		QuestãoVack novo = new QuestãoVack(vack, this);
		
		if(questoes.add(novo) == false) throw new operacaoNaoPermitidaException("O numero de questão deve ser unico e estar entre os numeros 1 e 16, tentativa de entrar com duas questões " + vack.numeroQuestao());

	}


	public VackResponse toVackResponse() {
		VackResponse response = new VackResponse(this.id,this.respondido, this.visuak, this.auditivo, this.cinestesico,
				this.leituraEscrita, retornarEstilo(), retornarEstiloPuro());

		return response;
	}

	public String retornarEstilo() {
	
		String estilo = "Seu Estilo de Aprendizado Predominante é o ";
		
		if (this.auditivo == 0 && this.visuak == 0 && this.cinestesico == 0 && this.leituraEscrita == 0)
			estilo = "Sem estilo definido";
		else if (this.auditivo > this.visuak  && this.auditivo > this.cinestesico  &&  this.auditivo > this.leituraEscrita)
			estilo += "Auditivo.";
		else if (this.visuak > this.auditivo  && this.visuak > this.cinestesico  &&  this.visuak > this.leituraEscrita)
			estilo += "Visual.";
		else if (this.cinestesico > this.auditivo  && this.cinestesico > this.visuak  &&  this.cinestesico > this.leituraEscrita)
			estilo += "Cinestesico.";
		else if (this.leituraEscrita > this.auditivo  && this.leituraEscrita > this.cinestesico  &&  this.leituraEscrita > this.visuak)
			estilo += "Leitura e Escrita.";
		else estilo +=  "Multimodal.";
		
		
		return estilo;
	}
	
	public String retornarEstiloPuro() {
		
		String estilo = "";
		
		if (this.auditivo == 0 && this.visuak == 0 && this.cinestesico == 0 && this.leituraEscrita == 0)
			estilo = "Sem estilo definido";
		else if (this.auditivo > this.visuak  && this.auditivo > this.cinestesico  &&  this.auditivo > this.leituraEscrita)
			estilo += "Auditivo";
		else if (this.visuak > this.auditivo  && this.visuak > this.cinestesico  &&  this.visuak > this.leituraEscrita)
			estilo += "Visual";
		else if (this.cinestesico > this.auditivo  && this.cinestesico > this.visuak  &&  this.cinestesico > this.leituraEscrita)
			estilo += "Cinestesico";
		else if (this.leituraEscrita > this.auditivo  && this.leituraEscrita > this.cinestesico  &&  this.leituraEscrita > this.visuak)
			estilo += "Leitura e Escrita";
		else estilo +=  "Multimodal";
		
		
		return estilo;
	}

	public Long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getVisuak() {
		return visuak;
	}

	public void setVisuak(int visuak) {
		this.visuak = visuak;
	}

	public int getAuditivo() {
		return auditivo;
	}

	public void setAuditivo(int auditivo) {
		this.auditivo = auditivo;
	}

	public int getCinestesico() {
		return cinestesico;
	}

	public void setCinestesico(int cinestesico) {
		this.cinestesico = cinestesico;
	}

	public int getLeituraEscrita() {
		return leituraEscrita;
	}

	public void setLeituraEscrita(int leituraEscrita) {
		this.leituraEscrita = leituraEscrita;
	}

	public Questionario getQuestionario() {
		return questionario;
	}

	public void setQuestionario(Questionario questionario) {
		this.questionario = questionario;
	}

	public void serar() {
		this.auditivo = 0;
		this.cinestesico = 0;
		this.visuak = 0;
		this.leituraEscrita = 0;

	}

	public Set<QuestãoVack> getQuestoes() {
		return questoes;
	}

	public void setQuestoes(Set<QuestãoVack> questoes) {
		this.questoes = questoes;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public boolean isRespondido() {
		return respondido;
	}

	public void setRespondido(boolean respondido) {
		this.respondido = respondido;
	}
}
