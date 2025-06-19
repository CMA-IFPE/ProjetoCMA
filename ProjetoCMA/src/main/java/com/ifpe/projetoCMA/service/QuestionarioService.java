package com.ifpe.projetoCMA.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ifpe.projetoCMA.controller.dto.request.HonneyRequest;
import com.ifpe.projetoCMA.controller.dto.request.VackRequest;
import com.ifpe.projetoCMA.controller.dto.response.HonneyResponse;
import com.ifpe.projetoCMA.controller.dto.response.QuestionarioResponse;
import com.ifpe.projetoCMA.controller.dto.response.VackResponse;
import com.ifpe.projetoCMA.entity.QuestionarioHonney;
import com.ifpe.projetoCMA.entity.QuestionarioVack;
import com.ifpe.projetoCMA.entity.Questionario;
import com.ifpe.projetoCMA.exception.responta404.EntidadeNaoEncontradaException;
import com.ifpe.projetoCMA.exception.resposta422.OperacaoNaoPermitidaException;
import com.ifpe.projetoCMA.repository.RepositorioQuestionarios;

@Service
public class QuestionarioService {

	private BCryptPasswordEncoder codSenha;
	private RepositorioQuestionarios questRepo;

	public QuestionarioService(RepositorioQuestionarios questRepo, BCryptPasswordEncoder codSenha) {
		this.questRepo = questRepo;
		this.codSenha = codSenha;
	}

	@Transactional
	public HonneyResponse responderHonney(HonneyRequest requisicao, long userId) {

		if (VerificarCampos.verificarTemCamposNulos(requisicao))
			throw new OperacaoNaoPermitidaException("nenhum campo pode ser nulo");

		Questionario questionario = retornarQuest(userId);

		QuestionarioHonney questHonney = questionario.getQuestHonney();

		questHonney.preecher(requisicao);

		questionario.setQuestHonney(questHonney);

		questionario = questRepo.save(questionario);

		return questionario.getQuestHonney().toHonneyResponse();

	}

	@Transactional
	public VackResponse responderVack(VackRequest dadosRequeridos, long userId) {
		if (VerificarCampos.verificarTemCamposNulos(dadosRequeridos))
			throw new OperacaoNaoPermitidaException("nenhum campo pode ser nulo");

		Questionario questionario = retornarQuest(userId);

		QuestionarioVack questionarioVack = questionario.getVack();

		questionarioVack.preecher(dadosRequeridos);

		questionario.setVack(questionarioVack);

		questionario = questRepo.save(questionario);

		return questionario.getVack().toVackResponse();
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
			throw new OperacaoNaoPermitidaException("senha incorreta");
		Questionario quest = retornarQuest(userId);

		if (codSenha.matches(senha, quest.getAutor().getSenha()) == false)
			throw new OperacaoNaoPermitidaException("senha incorreta");

		QuestionarioHonney honney = quest.getQuestHonney();

		honney.serar();

		quest.setQuestHonney(honney);

		quest = questRepo.save(quest);

		return quest.getQuestHonney().toHonneyResponse();
	};

	@Transactional
	public VackResponse deletarVack(String senha, long userId) {
		if (senha == null || senha.isBlank())
			throw new OperacaoNaoPermitidaException("senha em blanco ou nula");

		Questionario quest = retornarQuest(userId);
		if (codSenha.matches(senha, quest.getAutor().getSenha()) == false)
			throw new OperacaoNaoPermitidaException("senha incorreta");

		QuestionarioVack vack = quest.getVack();

		vack.serar();

		quest.setVack(vack);

		quest = questRepo.save(quest);

		return quest.getVack().toVackResponse();
	};

}
