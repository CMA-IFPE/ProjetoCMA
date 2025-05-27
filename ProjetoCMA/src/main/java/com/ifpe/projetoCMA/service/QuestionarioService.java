package com.ifpe.projetoCMA.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ifpe.projetoCMA.controller.dto.request.HonneyRequest;
import com.ifpe.projetoCMA.controller.dto.request.VackRequest;
import com.ifpe.projetoCMA.controller.dto.response.HonneyResponse;
import com.ifpe.projetoCMA.controller.dto.response.QuestionarioResponse;
import com.ifpe.projetoCMA.controller.dto.response.VackResponse;
import com.ifpe.projetoCMA.entity.QuestHonney;
import com.ifpe.projetoCMA.entity.QuestVack;
import com.ifpe.projetoCMA.entity.Questionario;
import com.ifpe.projetoCMA.exception.responta404.EntidadeNaoEncontradaException;
import com.ifpe.projetoCMA.exception.resposta422.operacaoNaoPermitidaException;
import com.ifpe.projetoCMA.repository.QuestaoVackRepositori;
import com.ifpe.projetoCMA.repository.QuestionarioRepositorio;

@Service
public class QuestionarioService {

	private BCryptPasswordEncoder codSenha;
	private QuestionarioRepositorio questRepo;

	public QuestionarioService(QuestionarioRepositorio questRepo, BCryptPasswordEncoder codSenha) {
		this.questRepo = questRepo;
		this.codSenha = codSenha;
	}

	@Transactional
	public HonneyResponse responderHonney(HonneyRequest request, long userId) {
		if (VerificarCampos.verificarTemCamposNulos(request))
			throw new operacaoNaoPermitidaException("nenhum campo pode ser nulo");

		Questionario quest = retornarQuest(userId);

		QuestHonney honney = quest.getQuestHonney();

		if (honney.getQuestoes().size() > 0) {
			honney.getQuestoes().clear();

		}

		honney.addQuestao(request.questao1()); // 1
		honney.addQuestao(request.questao2()); // 2
		honney.addQuestao(request.questao3()); // 3
		honney.addQuestao(request.questao4()); // 4
		honney.addQuestao(request.questao5()); // 5
		honney.addQuestao(request.questao6()); // 6
		honney.addQuestao(request.questao7()); // 7
		honney.addQuestao(request.questao8()); // 8
		honney.addQuestao(request.questao9()); // 9
		honney.addQuestao(request.questao10()); // 10
		honney.addQuestao(request.questao11()); // 11
		honney.addQuestao(request.questao12()); // 12
		honney.addQuestao(request.questao13()); // 13
		honney.addQuestao(request.questao14()); // 14
		honney.addQuestao(request.questao15()); // 15
		honney.addQuestao(request.questao16()); // 16
		honney.addQuestao(request.questao17()); // 17
		honney.addQuestao(request.questao18()); // 18
		honney.addQuestao(request.questao19()); // 19
		honney.addQuestao(request.questao20()); // 20
		honney.addQuestao(request.questao21()); // 21
		honney.addQuestao(request.questao22()); // 22
		honney.addQuestao(request.questao23()); // 23
		honney.addQuestao(request.questao24()); // 24
		honney.addQuestao(request.questao25()); // 25
		honney.addQuestao(request.questao26()); // 26
		honney.addQuestao(request.questao27()); // 27
		honney.addQuestao(request.questao28()); // 28
		honney.addQuestao(request.questao29()); // 29
		honney.addQuestao(request.questao30()); // 30
		honney.addQuestao(request.questao31()); // 31
		honney.addQuestao(request.questao32()); // 32
		honney.addQuestao(request.questao33()); // 33
		honney.addQuestao(request.questao34()); // 34
		honney.addQuestao(request.questao35()); // 35
		honney.addQuestao(request.questao36()); // 36
		honney.addQuestao(request.questao37()); // 37
		honney.addQuestao(request.questao38()); // 38
		honney.addQuestao(request.questao39()); // 39
		honney.addQuestao(request.questao40()); // 40
		honney.addQuestao(request.questao41()); // 41
		honney.addQuestao(request.questao42()); // 42
		honney.addQuestao(request.questao43()); // 43
		honney.addQuestao(request.questao44()); // 44
		honney.addQuestao(request.questao45()); // 45
		honney.addQuestao(request.questao46()); // 46
		honney.addQuestao(request.questao47()); // 47
		honney.addQuestao(request.questao48()); // 48
		honney.addQuestao(request.questao49()); // 49
		honney.addQuestao(request.questao50()); // 50
		honney.addQuestao(request.questao51()); // 51
		honney.addQuestao(request.questao52()); // 52
		honney.addQuestao(request.questao53()); // 53
		honney.addQuestao(request.questao54()); // 54
		honney.addQuestao(request.questao55()); // 55
		honney.addQuestao(request.questao56()); // 56
		honney.addQuestao(request.questao57()); // 57
		honney.addQuestao(request.questao58()); // 58
		honney.addQuestao(request.questao59()); // 59
		honney.addQuestao(request.questao60()); // 60
		honney.addQuestao(request.questao61()); // 61
		honney.addQuestao(request.questao62()); // 62
		honney.addQuestao(request.questao63()); // 63
		honney.addQuestao(request.questao64()); // 64
		honney.addQuestao(request.questao65()); // 65
		honney.addQuestao(request.questao66()); // 66
		honney.addQuestao(request.questao67()); // 67
		honney.addQuestao(request.questao68()); // 68
		honney.addQuestao(request.questao69()); // 69
		honney.addQuestao(request.questao70()); // 70
		honney.addQuestao(request.questao71()); // 71
		honney.addQuestao(request.questao72()); // 72
		honney.addQuestao(request.questao73()); // 73
		honney.addQuestao(request.questao74()); // 74
		honney.addQuestao(request.questao75()); // 75
		honney.addQuestao(request.questao76()); // 76
		honney.addQuestao(request.questao77()); // 77
		honney.addQuestao(request.questao78()); // 78
		honney.addQuestao(request.questao79()); // 79
		honney.addQuestao(request.questao80()); // 80

		honney.preecher(request);

		quest.setQuestHonney(honney);

		quest = questRepo.save(quest);

		return quest.getQuestHonney().toHonneyResponse();

	}

	public VackResponse responderVack(VackRequest request, long userId) {
		if (VerificarCampos.verificarTemCamposNulos(request))
			throw new operacaoNaoPermitidaException("nenhum campo pode ser nulo");

		Questionario quest = retornarQuest(userId);

		QuestVack vack = quest.getVack();

		if (vack.getQuestoes().size() > 0) {
			vack.getQuestoes().clear();

		}
		vack.addQuestao(request.questao1());
		vack.addQuestao(request.questao2());
		vack.addQuestao(request.questao3());
		vack.addQuestao(request.questao4());
		vack.addQuestao(request.questao5());
		vack.addQuestao(request.questao6());
		vack.addQuestao(request.questao7());
		vack.addQuestao(request.questao8());
		vack.addQuestao(request.questao9());
		vack.addQuestao(request.questao10());
		vack.addQuestao(request.questao11());
		vack.addQuestao(request.questao12());
		vack.addQuestao(request.questao13());
		vack.addQuestao(request.questao14());
		vack.addQuestao(request.questao15());
		vack.addQuestao(request.questao16());

		vack.preecher(request);

		quest.setVack(vack);

		quest = questRepo.save(quest);

		return quest.getVack().toVackResponse();
	}

	public QuestionarioResponse coletarQuestionario(long userId) {

		return retornarQuest(userId).toResponse();
	}

	@Transactional(readOnly = true)
	public Questionario retornarQuest(long id) {
		Questionario quest = questRepo.findByAutorId(id).orElseThrow(() -> new EntidadeNaoEncontradaException(
				"não foi possivel encontrar um questionário para este usuário"));

		return quest;
	}

	@Transactional
	public HonneyResponse deletarHonney(String senha, long userId) {
		if (senha == null || senha.isBlank())
			throw new operacaoNaoPermitidaException("senha incorreta");
		Questionario quest = retornarQuest(userId);

		if (codSenha.matches(senha, quest.getAutor().getSenha()) == false)
			throw new operacaoNaoPermitidaException("senha incorreta");

		QuestHonney honney = quest.getQuestHonney();

		honney.serar();

		quest.setQuestHonney(honney);

		quest = questRepo.save(quest);

		return quest.getQuestHonney().toHonneyResponse();
	};

	@Transactional
	public VackResponse deletarVack(String senha, long userId) {
		if (senha == null || senha.isBlank())
			throw new operacaoNaoPermitidaException("senha em blanco ou nula");

		Questionario quest = retornarQuest(userId);
		if (codSenha.matches(senha, quest.getAutor().getSenha()) == false)
			throw new operacaoNaoPermitidaException("senha incorreta");

		QuestVack vack = quest.getVack();

		vack.serar();

		quest.setVack(vack);

		quest = questRepo.save(quest);

		return quest.getVack().toVackResponse();
	};

}
