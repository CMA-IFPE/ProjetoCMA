package com.ifpe.projetoCMA.entity;

import java.util.LinkedHashSet;
import java.util.Set;

import com.ifpe.projetoCMA.controller.dto.request.HonneyRequest;
import com.ifpe.projetoCMA.controller.dto.request.QuestãoHoneyRequest;
import com.ifpe.projetoCMA.controller.dto.response.HonneyResponse;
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
@Table(name = "tb_questhonney")
public class QuestHonney {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private int pragmatico;
	private int teorico;
	private int ativo;
	private int referido;
	
	private boolean respondido;
	
	@OneToOne
	@JoinColumn(name = "questionario_id")
	private Questionario  questionario;
	
	@OneToMany(mappedBy = "qHonney", orphanRemoval = true, cascade = CascadeType.ALL)
	private Set<QuestãoHoney> questoes;
	
	
	public QuestHonney() {
		super();

	}
	
	public QuestHonney(Questionario  questionario) {
		super();
		this.questionario = questionario;
		this.questoes = new LinkedHashSet<QuestãoHoney>();
		this.respondido = false;

	}
	
	public QuestHonney(HonneyRequest honney,Questionario  questionario) {
		this.preecher(honney);
		this.questionario = questionario;
		this.questoes = new LinkedHashSet<QuestãoHoney>();

	}
	
	public void preecher(HonneyRequest honney) {
		this.pragmatico = honney.pragmatico();
		this.teorico = honney.teorico();
		this.ativo = honney.ativo();
		this.referido = honney.referido();
		this.respondido = true;


	}

	
	public String retornarEstilo() {
		String estilo = "Seu Estilo de Aprendizado Predominante é o ";

		if(this.ativo ==0 && this.pragmatico ==0 && this.referido ==0 && this.teorico == 0)estilo = "Sem estilo definido";
		
		if (this.ativo == 0 && this.pragmatico == 0 && this.referido == 0 && this.teorico == 0)
			estilo = "Sem estilo definido";
		
		else if (this.ativo > this.pragmatico  && this.ativo > this.referido  &&  this.ativo > this.teorico)
			estilo += "Ativo.";
		else if (this.pragmatico > this.ativo  && this.pragmatico > this.referido  &&  this.pragmatico > this.teorico)
			estilo += "Pragmatico.";
		else if (this.referido > this.ativo  && this.referido > this.pragmatico  &&  this.referido > this.teorico)
			estilo += "Reflexivo.";
		else if (this.teorico > this.ativo  && this.teorico > this.referido  &&  this.teorico > this.pragmatico)
			estilo += "Teorico.";
		else estilo +=  "Multimodal";
		
		
		return estilo;
	}
	
	public String retornarEstiloPuro() {
		String estilo = "";

		if(this.ativo ==0 && this.pragmatico ==0 && this.referido ==0 && this.teorico == 0)estilo = "Sem estilo definido";
		
		else if (this.ativo > this.pragmatico  && this.ativo > this.referido  &&  this.ativo > this.teorico)
			estilo += "Ativo";
		else if (this.pragmatico > this.ativo  && this.pragmatico > this.referido  &&  this.pragmatico > this.teorico)
			estilo += "Pragmatico";
		else if (this.referido > this.ativo  && this.referido > this.pragmatico  &&  this.referido > this.teorico)
			estilo += "Reflexivo";
		else if (this.teorico > this.ativo  && this.teorico > this.referido  &&  this.teorico > this.pragmatico)
			estilo += "Teorico";
		else estilo +=  "Multimodal";
		
		
		return estilo;
	}

	public void addQuestao(QuestãoHoneyRequest honey) {
		if(questoes.size()== 80) throw new operacaoNaoPermitidaException("só devem haver 80 questoes.");
		
		
		if(honey.numeroQuestao() >80 || honey.numeroQuestao() <1) throw new operacaoNaoPermitidaException("O numero de questão deve estar entre 1 e 80");
		if(honey.resposta() == null)  throw new operacaoNaoPermitidaException("A reposta da questão " + honey.numeroQuestao() +" esta nula.");

		QuestãoHoney novo = new QuestãoHoney(honey, this);
		
		if(questoes.add(novo) == false) throw new operacaoNaoPermitidaException("O numero da questão deve ser unico e estar entre os numeros 1 e 80, tentativa de entrar com duas questões número " + honey.numeroQuestao());

	}
	public HonneyResponse toHonneyResponse() {
		HonneyResponse response = new HonneyResponse(
				this.id,
				this.respondido,
				this.pragmatico,
				this.teorico,
				this.ativo,
				this.referido,
				retornarEstilo(),
				retornarEstiloPuro());
		
		return response;
	}
	
	public int getPragmatico() {
		return pragmatico;
	}

	public void setPragmatico(int pragmatico) {
		this.pragmatico = pragmatico;
	}

	public int getTeorico() {
		return teorico;
	}

	public void setTeorico(int teorico) {
		this.teorico = teorico;
	}

	public int getAtivo() {
		return ativo;
	}

	public void setAtivo(int ativo) {
		this.ativo = ativo;
	}

	public int getReferido() {
		return referido;
	}

	public void setReferido(int referido) {
		this.referido = referido;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Questionario getQuestionario() {
		return questionario;
	}

	public void setQuestionario(Questionario questionario) {
		this.questionario = questionario;
	}

	public void serar() {
		this.pragmatico =0;
		this.teorico = 0;
		this.ativo = 0;
		this.referido = 0;
		
	}

	public Set<QuestãoHoney> getQuestoes() {
		return questoes;
	}

	public void setQuestoes(Set<QuestãoHoney> questoes) {
		this.questoes = questoes;
	}

	public boolean isRespondido() {
		return respondido;
	}

	public void setRespondido(boolean respondido) {
		this.respondido = respondido;
	}
	
	

	
}
