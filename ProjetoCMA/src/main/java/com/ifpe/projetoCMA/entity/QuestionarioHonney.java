package com.ifpe.projetoCMA.entity;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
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
public class QuestionarioHonney {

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
	private Questionario questionario;

	@OneToMany(mappedBy = "qHonney", orphanRemoval = true, cascade = CascadeType.ALL)
	private Set<HonneyQuestao> questoes;

	public QuestionarioHonney() {
		super();

	}

	public QuestionarioHonney(Questionario questionario) {
		super();
		this.questionario = questionario;
		this.questoes = new LinkedHashSet<HonneyQuestao>();
		this.respondido = false;

	}

	public QuestionarioHonney(HonneyRequest honney, Questionario questionario) {
		this.preecher(honney);
		this.questionario = questionario;
		this.questoes = new LinkedHashSet<HonneyQuestao>();

	}

	public void preecher(HonneyRequest dadosRequisicao) {

		this.pragmatico = dadosRequisicao.pragmatico();
		this.teorico = dadosRequisicao.teorico();
		this.ativo = dadosRequisicao.ativo();
		this.referido = dadosRequisicao.referido();
		this.respondido = true;

		this.getQuestoes().clear();

		this.addQuestao(dadosRequisicao.questao1()); // 1
		this.addQuestao(dadosRequisicao.questao2()); // 2
		this.addQuestao(dadosRequisicao.questao3()); // 3
		this.addQuestao(dadosRequisicao.questao4()); // 4
		this.addQuestao(dadosRequisicao.questao5()); // 5
		this.addQuestao(dadosRequisicao.questao6()); // 6
		this.addQuestao(dadosRequisicao.questao7()); // 7
		this.addQuestao(dadosRequisicao.questao8()); // 8
		this.addQuestao(dadosRequisicao.questao9()); // 9
		this.addQuestao(dadosRequisicao.questao10()); // 10
		this.addQuestao(dadosRequisicao.questao11()); // 11
		this.addQuestao(dadosRequisicao.questao12()); // 12
		this.addQuestao(dadosRequisicao.questao13()); // 13
		this.addQuestao(dadosRequisicao.questao14()); // 14
		this.addQuestao(dadosRequisicao.questao15()); // 15
		this.addQuestao(dadosRequisicao.questao16()); // 16
		this.addQuestao(dadosRequisicao.questao17()); // 17
		this.addQuestao(dadosRequisicao.questao18()); // 18
		this.addQuestao(dadosRequisicao.questao19()); // 19
		this.addQuestao(dadosRequisicao.questao20()); // 20
		this.addQuestao(dadosRequisicao.questao21()); // 21
		this.addQuestao(dadosRequisicao.questao22()); // 22
		this.addQuestao(dadosRequisicao.questao23()); // 23
		this.addQuestao(dadosRequisicao.questao24()); // 24
		this.addQuestao(dadosRequisicao.questao25()); // 25
		this.addQuestao(dadosRequisicao.questao26()); // 26
		this.addQuestao(dadosRequisicao.questao27()); // 27
		this.addQuestao(dadosRequisicao.questao28()); // 28
		this.addQuestao(dadosRequisicao.questao29()); // 29
		this.addQuestao(dadosRequisicao.questao30()); // 30
		this.addQuestao(dadosRequisicao.questao31()); // 31
		this.addQuestao(dadosRequisicao.questao32()); // 32
		this.addQuestao(dadosRequisicao.questao33()); // 33
		this.addQuestao(dadosRequisicao.questao34()); // 34
		this.addQuestao(dadosRequisicao.questao35()); // 35
		this.addQuestao(dadosRequisicao.questao36()); // 36
		this.addQuestao(dadosRequisicao.questao37()); // 37
		this.addQuestao(dadosRequisicao.questao38()); // 38
		this.addQuestao(dadosRequisicao.questao39()); // 39
		this.addQuestao(dadosRequisicao.questao40()); // 40
		this.addQuestao(dadosRequisicao.questao41()); // 41
		this.addQuestao(dadosRequisicao.questao42()); // 42
		this.addQuestao(dadosRequisicao.questao43()); // 43
		this.addQuestao(dadosRequisicao.questao44()); // 44
		this.addQuestao(dadosRequisicao.questao45()); // 45
		this.addQuestao(dadosRequisicao.questao46()); // 46
		this.addQuestao(dadosRequisicao.questao47()); // 47
		this.addQuestao(dadosRequisicao.questao48()); // 48
		this.addQuestao(dadosRequisicao.questao49()); // 49
		this.addQuestao(dadosRequisicao.questao50()); // 50
		this.addQuestao(dadosRequisicao.questao51()); // 51
		this.addQuestao(dadosRequisicao.questao52()); // 52
		this.addQuestao(dadosRequisicao.questao53()); // 53
		this.addQuestao(dadosRequisicao.questao54()); // 54
		this.addQuestao(dadosRequisicao.questao55()); // 55
		this.addQuestao(dadosRequisicao.questao56()); // 56
		this.addQuestao(dadosRequisicao.questao57()); // 57
		this.addQuestao(dadosRequisicao.questao58()); // 58
		this.addQuestao(dadosRequisicao.questao59()); // 59
		this.addQuestao(dadosRequisicao.questao60()); // 60
		this.addQuestao(dadosRequisicao.questao61()); // 61
		this.addQuestao(dadosRequisicao.questao62()); // 62
		this.addQuestao(dadosRequisicao.questao63()); // 63
		this.addQuestao(dadosRequisicao.questao64()); // 64
		this.addQuestao(dadosRequisicao.questao65()); // 65
		this.addQuestao(dadosRequisicao.questao66()); // 66
		this.addQuestao(dadosRequisicao.questao67()); // 67
		this.addQuestao(dadosRequisicao.questao68()); // 68
		this.addQuestao(dadosRequisicao.questao69()); // 69
		this.addQuestao(dadosRequisicao.questao70()); // 70
		this.addQuestao(dadosRequisicao.questao71()); // 71
		this.addQuestao(dadosRequisicao.questao72()); // 72
		this.addQuestao(dadosRequisicao.questao73()); // 73
		this.addQuestao(dadosRequisicao.questao74()); // 74
		this.addQuestao(dadosRequisicao.questao75()); // 75
		this.addQuestao(dadosRequisicao.questao76()); // 76
		this.addQuestao(dadosRequisicao.questao77()); // 77
		this.addQuestao(dadosRequisicao.questao78()); // 78
		this.addQuestao(dadosRequisicao.questao79()); // 79
		this.addQuestao(dadosRequisicao.questao80()); // 80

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

		if (this.ativo == 0 && this.pragmatico == 0 && this.referido == 0 && this.teorico == 0)
			estilo.add("Sem estilo definido");
		else if (this.ativo > this.pragmatico && this.ativo > this.referido && this.ativo > this.teorico)
			estilo.add("Ativo");
		else if (this.pragmatico > this.ativo && this.pragmatico > this.referido && this.pragmatico > this.teorico)
			estilo.add("Pragmatico");
		else if (this.referido > this.ativo && this.referido > this.pragmatico && this.referido > this.teorico)
			estilo.add("Reflexivo");
		else if (this.teorico > this.ativo && this.teorico > this.referido && this.teorico > this.pragmatico)
			estilo.add("Teorico");
		else
			estilo = testeMultmodal();

		return estilo;
	}

	private List<String> testeMultmodal() {

		int maior = ativo;
		if (pragmatico > maior)
			maior = pragmatico;
		if (referido > maior)
			maior = referido;
		if (teorico > maior)
			maior = teorico;

		List<String> multModal = new ArrayList<String>();

		if (ativo == maior)
			multModal.add("Ativo");
		if (pragmatico == maior)
			multModal.add("Pragmatico");
		if (referido == maior)
			multModal.add("Reflexivo");
		if (teorico == maior)
			multModal.add("Teorico");

		return multModal;
	};

	public void addQuestao(QuestãoHoneyRequest honey) {
		if (questoes.size() == 80)
			throw new operacaoNaoPermitidaException("só devem haver 80 questoes.");

		if (honey.numeroQuestao() > 80 || honey.numeroQuestao() < 1)
			throw new operacaoNaoPermitidaException("O numero de questão deve estar entre 1 e 80");
		if (honey.resposta() == null)
			throw new operacaoNaoPermitidaException("A reposta da questão " + honey.numeroQuestao() + " esta nula.");

		HonneyQuestao novo = new HonneyQuestao(honey, this);

		if (questoes.add(novo) == false)
			throw new operacaoNaoPermitidaException(
					"O numero da questão deve ser unico e estar entre os numeros 1 e 80, tentativa de entrar com duas questões número "
							+ honey.numeroQuestao());

	}

	public HonneyResponse toHonneyResponse() {
		HonneyResponse response = new HonneyResponse(this.id, this.respondido, this.pragmatico, this.teorico,
				this.ativo, this.referido, retornarEstilo(), retornarEstiloPuro());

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
		this.pragmatico = 0;
		this.teorico = 0;
		this.ativo = 0;
		this.referido = 0;

	}

	public Set<HonneyQuestao> getQuestoes() {
		return questoes;
	}

	public void setQuestoes(Set<HonneyQuestao> questoes) {
		this.questoes = questoes;
	}

	public boolean isRespondido() {
		return respondido;
	}

	public void setRespondido(boolean respondido) {
		this.respondido = respondido;
	}

}
