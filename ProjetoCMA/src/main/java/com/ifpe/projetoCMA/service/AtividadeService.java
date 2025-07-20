package com.ifpe.projetoCMA.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ifpe.projetoCMA.controller.dto.request.AtividadeRequest;
import com.ifpe.projetoCMA.controller.dto.response.AtividadeResponse;
import com.ifpe.projetoCMA.entity.Atividades;
import com.ifpe.projetoCMA.entity.Coreografia;
import com.ifpe.projetoCMA.entity.Usuario;
import com.ifpe.projetoCMA.exception.outrasRespostas.CredenciaisInvalidasException;
import com.ifpe.projetoCMA.exception.outrasRespostas.RecursoJaExisteException;
import com.ifpe.projetoCMA.exception.responta404.EntidadeNaoEncontradaException;
import com.ifpe.projetoCMA.exception.resposta422.CamposBrancosOuNulosException;
import com.ifpe.projetoCMA.exception.resposta422.OperacaoNaoPermitidaException;
import com.ifpe.projetoCMA.repository.RepositorioAtividades;
import com.ifpe.projetoCMA.repository.RepositorioCoreografia;

@Service
public class AtividadeService {
	@Autowired
	private RepositorioCoreografia coreoRepo;

	@Autowired
	private RepositorioAtividades repositorio;

	@Autowired
	private BCryptPasswordEncoder encoder;

	public AtividadeService() {
	}

	public AtividadeResponse criarAtividades(Long userID, Long coreoID, AtividadeRequest dadosRequeridos) {

		if (coreoID == null)
			throw new CamposBrancosOuNulosException("Id da coreografia se encontra nulo");

		Coreografia entidadeCoreografia = coreoRepo.findByIdAndAutor_Id(coreoID, userID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Coreografia não existe ou não pertence a esse usuário"));

		if (dadosRequeridos.nome() == null || dadosRequeridos.nome().isBlank())
			throw new CamposBrancosOuNulosException("Nome da atividade não pode ser nulo");

		if (repositorio.existsByNomeAndCoreografiaId(dadosRequeridos.nome(), entidadeCoreografia.getId()) == true)
			throw new RecursoJaExisteException("coreografia já tem essa atividade");

		Atividades entidadeAtividade = new Atividades();

		entidadeAtividade.setNome(dadosRequeridos.nome());
		entidadeAtividade.setConteudo(dadosRequeridos.conteudo());

		entidadeCoreografia.adicionarAtividade(entidadeAtividade);
		entidadeAtividade.setCoreografia(entidadeCoreografia);
		entidadeAtividade = repositorio.save(entidadeAtividade);

		return new AtividadeResponse(entidadeAtividade.getId(), entidadeAtividade.getNome(),
				entidadeAtividade.getConteudo());
	}

	public AtividadeResponse adicionarConteudo(Long userID, Long coreoId, Long atividadeId, List<String> conteudos) {
		if (coreoId == null)
			throw new CamposBrancosOuNulosException("Id da coreografia se encontra nulo");
		if (atividadeId == null)
			throw new CamposBrancosOuNulosException("Id da atividade se encontra nulo");

		Atividades entidadeAtividade = repositorio.findByIdAndCoreografiaId(atividadeId, coreoId).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Atividade não existe ou não pertence a esse usuário"));

		if (entidadeAtividade.getCoreografia().getAutor().getId() != userID)
			throw new OperacaoNaoPermitidaException("a atividade não pertence ao usuário");
		for (String conteudo : conteudos) {

			if (conteudo != null && conteudo.isBlank() == false)
				entidadeAtividade.adicionarConteudo(conteudo);
		}
		entidadeAtividade = repositorio.save(entidadeAtividade);

		return new AtividadeResponse(entidadeAtividade.getId(), entidadeAtividade.getNome(),
				entidadeAtividade.getConteudo());
	}

	public void excluirAtividade(Long userID, Long coreoId, Long atividadeId, String senha) {
		if (coreoId == null)
			throw new CamposBrancosOuNulosException("Id da coreografia se encontra nulo");
		if (atividadeId == null)
			throw new CamposBrancosOuNulosException("Id da atividade se encontra nulo");
		if (senha == null)
			throw new CamposBrancosOuNulosException("Senha necessária para excluir está nula");

		Atividades entidadeAtividade = repositorio.findByIdAndCoreografiaId(atividadeId, coreoId).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Atividade não existe ou não pertence a esse usuário"));

		Usuario entidadeAutor = entidadeAtividade.getCoreografia().getAutor();

		if (entidadeAutor.getId() != userID)
			throw new OperacaoNaoPermitidaException("a atividade não pertence ao usuário");

		if (encoder.matches(senha, entidadeAutor.getSenha()))
			repositorio.delete(entidadeAtividade);
		else
			throw new CredenciaisInvalidasException("Deleção negada ");
	}

	public Page<AtividadeResponse> listarAtividades(Long userId, PageRequest pagina, Long coreoId) {
		if (coreoId == null)
			throw new CamposBrancosOuNulosException("O id da coreografia chegaram nulos.");

		Page<Atividades> resposta = repositorio.findAllByCoreografiaId(coreoId, pagina);

		return resposta.map(x -> new AtividadeResponse(x.getId(), x.getNome(), x.getConteudo()));
	}

}
