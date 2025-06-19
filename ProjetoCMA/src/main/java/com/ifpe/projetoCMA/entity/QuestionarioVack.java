package com.ifpe.projetoCMA.entity;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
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
public class QuestionarioVack {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private int visuak;
	private int auditivo;
	private int cinestesico;
	private int leituraEscrita;
	private boolean respondido;

	@OneToMany(mappedBy = "qVack", orphanRemoval = true, cascade = CascadeType.ALL)
	Set<VackQuestao> questoes;

	@OneToOne
	@JoinColumn(name = "questionario_id")
	private Questionario questionario;

	public QuestionarioVack() {
		super();
		this.questoes = new LinkedHashSet<VackQuestao>();

	};

	public QuestionarioVack(Questionario questionario) {
		super();
		this.questionario = questionario;
		this.questoes = new LinkedHashSet<VackQuestao>();
		this.respondido = false;

	}

	public QuestionarioVack(VackRequest vack, Questionario questionario) {
		this.preecher(vack);
		this.questionario = questionario;
		this.questoes = new LinkedHashSet<VackQuestao>();

	}

	public void preecher(VackRequest dadosRequeridos) {
		this.auditivo = dadosRequeridos.auditivo();
		this.cinestesico = dadosRequeridos.cinestesico();
		this.visuak = dadosRequeridos.visuak();
		this.leituraEscrita = dadosRequeridos.leituraEscrita();
		this.respondido = true;
		
		this.getQuestoes().clear();

		this.addQuestao(dadosRequeridos.questao1());
		this.addQuestao(dadosRequeridos.questao2());
		this.addQuestao(dadosRequeridos.questao3());
		this.addQuestao(dadosRequeridos.questao4());
		this.addQuestao(dadosRequeridos.questao5());
		this.addQuestao(dadosRequeridos.questao6());
		this.addQuestao(dadosRequeridos.questao7());
		this.addQuestao(dadosRequeridos.questao8());
		this.addQuestao(dadosRequeridos.questao9());
		this.addQuestao(dadosRequeridos.questao10());
		this.addQuestao(dadosRequeridos.questao11());
		this.addQuestao(dadosRequeridos.questao12());
		this.addQuestao(dadosRequeridos.questao13());
		this.addQuestao(dadosRequeridos.questao14());
		this.addQuestao(dadosRequeridos.questao15());
		this.addQuestao(dadosRequeridos.questao16());

	}

	public void addQuestao(QuestãoVackRequest vack) {
		if (vack.numeroQuestao() > 16 || vack.numeroQuestao() < 1)
			throw new operacaoNaoPermitidaException("O numero de questão deve estar entre 1 e 16");
		if (vack.A() == null || vack.B() == null || vack.C() == null || vack.D() == null)
			throw new operacaoNaoPermitidaException(
					"Algumas das letras da questões " + vack.numeroQuestao() + " estão nulas.");

		VackQuestao novo = new VackQuestao(vack, this);

		if (questoes.add(novo) == false)
			throw new operacaoNaoPermitidaException(
					"O numero de questão deve ser unico e estar entre os numeros 1 e 16, tentativa de entrar com duas questões "
							+ vack.numeroQuestao());

	}

	public VackResponse toVackResponse() {
		VackResponse response = new VackResponse(this.id, this.respondido, this.visuak, this.auditivo, this.cinestesico,
				this.leituraEscrita, retornarEstilo(), retornarEstiloPuro());

		return response;
	}

	public String retornarEstilo() {

		String estilo = "Seu Estilo de Aprendizado Predominante é o ";
		List<String> resultado = retornarEstiloPuro();

		if (resultado.size() > 1)
			estilo += "Multimodal";
		else
			estilo += resultado.get(0);

		return estilo;
	}

	public List<String> retornarEstiloPuro() {

		List<String> estilo = new ArrayList<String>();

		if (this.auditivo == 0 && this.visuak == 0 && this.cinestesico == 0 && this.leituraEscrita == 0)
			estilo.add("Sem estilo definido");
		else if (this.auditivo > this.visuak && this.auditivo > this.cinestesico && this.auditivo > this.leituraEscrita)
			estilo.add("Auditivo");
		else if (this.visuak > this.auditivo && this.visuak > this.cinestesico && this.visuak > this.leituraEscrita)
			estilo.add("Visual");
		else if (this.cinestesico > this.auditivo && this.cinestesico > this.visuak
				&& this.cinestesico > this.leituraEscrita)
			estilo.add("Cinestesico");
		else if (this.leituraEscrita > this.auditivo && this.leituraEscrita > this.cinestesico
				&& this.leituraEscrita > this.visuak)
			estilo.add("Leitura e Escrita");
		else
			estilo = testeMultmodal();

		return estilo;
	}

	private List<String> testeMultmodal() {

		int maior = auditivo;
		if (visuak > maior)
			maior = visuak;
		if (cinestesico > maior)
			maior = cinestesico;
		if (leituraEscrita > maior)
			maior = leituraEscrita;

		List<String> multModal = new ArrayList<String>();

		if (auditivo == maior)
			multModal.add("Auditivo");
		if (visuak == maior)
			multModal.add("Visual");
		if (cinestesico == maior)
			multModal.add("Cinestesico");
		if (leituraEscrita == maior)
			multModal.add("Leitura e Escrita");

		return multModal;
	};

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

	public Set<VackQuestao> getQuestoes() {
		return questoes;
	}

	public void setQuestoes(Set<VackQuestao> questoes) {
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
