package com.ifpe.projetoCMA.service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ifpe.projetoCMA.controller.dto.AspectosDTO;
import com.ifpe.projetoCMA.controller.dto.MaterialDTO;
import com.ifpe.projetoCMA.controller.dto.MomentoDTO;
import com.ifpe.projetoCMA.controller.dto.PlataformaDTO;
import com.ifpe.projetoCMA.controller.dto.RecursosIndividuaDTO;
import com.ifpe.projetoCMA.controller.dto.request.CoreoDidaticaRequest;
import com.ifpe.projetoCMA.controller.dto.response.CoreoDidaticaResponse;
import com.ifpe.projetoCMA.entity.Aspectos;
import com.ifpe.projetoCMA.entity.CoreoDidatica;
import com.ifpe.projetoCMA.entity.Materiais;
import com.ifpe.projetoCMA.entity.Momento;
import com.ifpe.projetoCMA.entity.Plataforma;
import com.ifpe.projetoCMA.entity.RecursosIndividua;
import com.ifpe.projetoCMA.entity.Turma;
import com.ifpe.projetoCMA.entity.Usuario;
import com.ifpe.projetoCMA.entity.metodo;
import com.ifpe.projetoCMA.exception.responta404.EntidadeNaoEncontradaException;
import com.ifpe.projetoCMA.exception.resposta422.OperacaoNaoPermitidaException;
import com.ifpe.projetoCMA.repository.RepositorioCoreoDidatica;
import com.ifpe.projetoCMA.repository.RepositorioTurmas;
import com.ifpe.projetoCMA.repository.RepositorioUsuarios;

@Service
public class CoreoDidaticaService {

	@Autowired
	RepositorioTurmas turmaRepo;

	@Autowired
	RepositorioUsuarios userRepo;

	@Autowired
	RepositorioCoreoDidatica repositorio;

	@Transactional
	public CoreoDidaticaResponse criar(Long turmaid, CoreoDidaticaRequest request, Long professorID) {

		if (VerificarCampos.verificarTemCamposNulos(request))
			throw new OperacaoNaoPermitidaException(
					"Nenhum Campo das Informações da Coreografia Didatica Deve ser Nulo.");

		Turma turma = turmaRepo.findById(turmaid)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Turma não foi encontrada."));

		Usuario professor = userRepo.findById(professorID)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Professor não foi encontrada."));

		if (turma.getProfessor().equals(professor) != true)
			throw new OperacaoNaoPermitidaException("Professor não é o professor da turma.");

		CoreoDidatica entidade = new CoreoDidatica(request, professor, turma);

		entidade.setPermissaoacesso(request.acesso());
		if (request.aspectosdto() != null) {

			final CoreoDidatica coreo = entidade;

			List<Aspectos> aspectos = request.aspectosdto().stream().map(x -> new Aspectos(x, coreo))
					.collect(Collectors.toList());

			entidade.setAspectos(aspectos);
		}

		if (request.materiaisdto() != null) {

			final CoreoDidatica coreo = entidade;

			List<Materiais> materia = request.materiaisdto().stream().map(x -> new Materiais(x, coreo))
					.collect(Collectors.toList());

			entidade.setMateriais(materia);
		}

		if (request.prataformasdigitaisdto() != null) {

			final CoreoDidatica coreo = entidade;

			List<Plataforma> plataforma = request.prataformasdigitaisdto().stream().map(x -> new Plataforma(x, coreo))
					.collect(Collectors.toList());

			entidade.setPrataformasdigitais(plataforma);
		}

		if (request.recursosIndividuadto() != null) {

			final CoreoDidatica coreo = entidade;

			List<RecursosIndividua> recursos = request.recursosIndividuadto().stream()
					.map(x -> new RecursosIndividua(x, coreo)).collect(Collectors.toList());

			entidade.setRecursosIndividua(recursos);
		}

		if (request.momentosdto() != null) {

			final CoreoDidatica coreo = entidade;

			List<Momento> momentos = request.momentosdto().stream().map(x -> {

				Momento m = new Momento(x, coreo);

				List<metodo> metodos = x.metodos().stream().map(y -> new metodo(y, m)).collect(Collectors.toList());

				m.setMetodos(metodos);
				return m;
			}).collect(Collectors.toList());

			entidade.setMomentos(momentos);
		}

		entidade.setDataCricao(OffsetDateTime.now());

		turma.getCoreografiasDidatica().add(entidade);

		professor.getCoreoDidaticas().add(entidade);

		entidade = repositorio.save(entidade);

		return entidade.toResponse();
	}

	@Transactional
	public CoreoDidaticaResponse alterar(Long turmaid, Long didaticaId, CoreoDidaticaRequest request,
			Long professorID) {

		Boolean alterado = false;

		CoreoDidatica entidade = repositorio.findById(didaticaId)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Coreografia didatica não foi encontrada."));

		if (entidade.getProfessor().getId().equals(professorID) == false)
			throw new OperacaoNaoPermitidaException("Professor não é o proprietário da coreografia.");

		if (entidade.getTurmaproprietaria().getId().equals(turmaid) == false)
			throw new OperacaoNaoPermitidaException("Coreografia não pertence essa turma.");

		// Confirmando se há alguma mudança.

		if (request.conteudo() != null || request.conteudo().isBlank() == false) {
			if (request.conteudo().equals(entidade.getConteudo())) {
				alterado = true;
				entidade.setConteudo(request.conteudo());
			}
		}

		if (request.duracaoaula() != null) {
			if (request.duracaoaula().equals(entidade.getDuracaoaula()) == false) {
				alterado = true;
				entidade.setDuracaoaula(request.duracaoaula());
			}
		}

		if (request.metaaprendizagem() != null || request.metaaprendizagem().isBlank() == false) {
			if (request.metaaprendizagem().equals(entidade.getMetaaprendizagem()) == false) {
				alterado = true;
				entidade.setMetaaprendizagem(request.metaaprendizagem());
			}
		}

		if (request.metodologiaativa() != null || request.metodologiaativa().isBlank() == false) {
			if (request.metodologiaativa().equals(entidade.getMetodologiaativa()) == false) {
				alterado = true;
				entidade.setMetodologiaativa(request.metodologiaativa());
			}
		}

		if (request.quantidadeaulas() != null) {
			if (request.quantidadeaulas().equals(entidade.getQuantidadeaulas()) == false) {
				alterado = true;
				entidade.setQuantidadeaulas(request.quantidadeaulas());
			}
		}

		if (request.modalidadeaula() != null || request.modalidadeaula().isBlank() == false) {
			if (request.modalidadeaula().equals(entidade.getModalidadeaula()) == false) {
				alterado = true;
				entidade.setModalidadeaula(request.modalidadeaula());
			}
		}

		if (request.opsfpip() != null || request.opsfpip().isBlank() == false) {
			if (request.opsfpip().equals(entidade.getOpsfpip()) == false) {
				alterado = true;
				entidade.setOpsfpip(request.opsfpip());
			}
		}

		if (alterado != true)
			throw new OperacaoNaoPermitidaException("Nenhuma mudança foi realizada.");

		entidade = repositorio.save(entidade);

		return entidade.toResponse();

	}

	@Transactional
	public void deletar(Long turmaid, Long didaticaId, Long professorID) {

		CoreoDidatica entidade = repositorio.findById(didaticaId)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Coreografia didatica não foi encontrada."));

		if (entidade.getProfessor().getId().equals(professorID) == false)
			throw new OperacaoNaoPermitidaException("Professor não é o proprietário da coreografia.");

		if (entidade.getTurmaproprietaria().getId().equals(turmaid) == false)
			throw new OperacaoNaoPermitidaException("Coreografia não pertence essa turma.");

		repositorio.delete(entidade);
	}

	@Transactional
	public CoreoDidaticaResponse anexarMateriais(Long turmaid, Long didaticaId, List<MaterialDTO> request,
			long professorID) {

		CoreoDidatica entidade = repositorio.findById(didaticaId)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Coreografia didatica não foi encontrada."));

		if (entidade.getProfessor().getId().equals(professorID) == false)
			throw new OperacaoNaoPermitidaException("Professor não é o proprietário da coreografia.");

		if (entidade.getTurmaproprietaria().getId().equals(turmaid) == false)
			throw new OperacaoNaoPermitidaException("Coreografia não pertence essa turma.");

		for (MaterialDTO m : request) {

			if (VerificarCampos.verificarTemCamposNulos(m))
				throw new OperacaoNaoPermitidaException(
						"Nenhum Campo das Informação de Nenhum dos Materiais Deve ser Nulo.");

			entidade.getMateriais().add(new Materiais(m, entidade));
		}

		entidade = repositorio.save(entidade);

		return entidade.toResponse();
	}

	@Transactional
	public CoreoDidaticaResponse anexarPlataforma(Long turmaid, Long didaticaId, List<PlataformaDTO> request,
			long professorID) {

		CoreoDidatica entidade = repositorio.findById(didaticaId)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Coreografia didatica não foi encontrada."));

		if (entidade.getProfessor().getId().equals(professorID) == false)
			throw new OperacaoNaoPermitidaException("Professor não é o proprietário da coreografia.");

		if (entidade.getTurmaproprietaria().getId().equals(turmaid) == false)
			throw new OperacaoNaoPermitidaException("Coreografia não pertence essa turma.");

		for (PlataformaDTO m : request) {

			if (VerificarCampos.verificarTemCamposNulos(m))
				throw new OperacaoNaoPermitidaException(
						"Nenhum Campo das Informação de Nenhum das Plataformas digitais Deve ser Nulo.");

			entidade.getPrataformasdigitais().add(new Plataforma(m, entidade));
		}

		entidade = repositorio.save(entidade);

		return entidade.toResponse();
	}

	@Transactional
	public CoreoDidaticaResponse anexarMomento(Long turmaid, Long didaticaId, List<MomentoDTO> request,
			long professorID) {

		CoreoDidatica entidade = repositorio.findById(didaticaId)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Coreografia didatica não foi encontrada."));

		if (entidade.getProfessor().getId().equals(professorID) == false)
			throw new OperacaoNaoPermitidaException("Professor não é o proprietário da coreografia.");

		if (entidade.getTurmaproprietaria().getId().equals(turmaid) == false)
			throw new OperacaoNaoPermitidaException("Coreografia não pertence essa turma.");

		for (MomentoDTO m : request) {

			if (VerificarCampos.verificarTemCamposNulos(m))
				throw new OperacaoNaoPermitidaException(
						"Nenhum Campo das Informação de Nenhum das Momentos Deve ser Nulo.");

			entidade.getMomentos().add(new Momento(m, entidade));
		}

		entidade = repositorio.save(entidade);

		return entidade.toResponse();
	}

	@Transactional
	public CoreoDidaticaResponse anexarRecursosIndividua(Long turmaid, Long didaticaId,
			List<RecursosIndividuaDTO> request, long professorID) {

		CoreoDidatica entidade = repositorio.findById(didaticaId)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Coreografia didatica não foi encontrada."));

		if (entidade.getProfessor().getId().equals(professorID) == false)
			throw new OperacaoNaoPermitidaException("Professor não é o proprietário da coreografia.");

		if (entidade.getTurmaproprietaria().getId().equals(turmaid) == false)
			throw new OperacaoNaoPermitidaException("Coreografia não pertence essa turma.");

		for (RecursosIndividuaDTO m : request) {

			if (VerificarCampos.verificarTemCamposNulos(m))
				throw new OperacaoNaoPermitidaException(
						"Nenhum Campo das Informação de Nenhum das Momentos Deve ser Nulo.");

			entidade.getRecursosIndividua().add(new RecursosIndividua(m, entidade));
		}

		entidade = repositorio.save(entidade);

		return entidade.toResponse();

	}

	@Transactional
	public CoreoDidaticaResponse anexarAspectos(Long turmaid, Long didaticaId, List<AspectosDTO> request,
			long professorID) {

		CoreoDidatica entidade = repositorio.findById(didaticaId)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Coreografia didatica não foi encontrada."));

		if (entidade.getProfessor().getId().equals(professorID) == false)
			throw new OperacaoNaoPermitidaException("Professor não é o proprietário da coreografia.");

		if (entidade.getTurmaproprietaria().getId().equals(turmaid) == false)
			throw new OperacaoNaoPermitidaException("Coreografia não pertence essa turma.");

		for (AspectosDTO m : request) {

			if (VerificarCampos.verificarTemCamposNulos(m))
				throw new OperacaoNaoPermitidaException(
						"Nenhum Campo das Informação de Nenhum das Momentos Deve ser Nulo.");

			entidade.getAspectos().add(new Aspectos(m, entidade));
		}

		entidade = repositorio.save(entidade);

		return entidade.toResponse();

	}

	@Transactional
	public void permitirCoreografia(Long turmaid, Long didaticaId, long professorID) {
		CoreoDidatica entidade = repositorio.findById(didaticaId)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Coreografia didatica não foi encontrada."));

		if (entidade.getProfessor().getId().equals(professorID) == false)
			throw new OperacaoNaoPermitidaException("Professor não é o proprietário da coreografia.");

		if (entidade.getTurmaproprietaria().getId().equals(turmaid) == false)
			throw new OperacaoNaoPermitidaException("Coreografia não pertence essa turma.");

		entidade.setPermissaoacesso(!entidade.getPermissaoacesso());

		repositorio.save(entidade);
	}

	@Transactional(readOnly = true)
	public Page<CoreoDidaticaResponse> listar(Long turmaid, long professorID, PageRequest pagina) {
		Turma turma = turmaRepo.findById(turmaid)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Turma não foi encontrada."));

		if (turma.getProfessor().getId().equals(professorID))
			return repositorio.findAllByTurmaproprietaria(turma, pagina).map(x -> x.toResponse());
		else
			return repositorio.findAllByTurmaproprietariaAndPermissaoacesso(turma, true, pagina)
					.map(x -> x.toResponse());

	}

	@Transactional(readOnly = true)
	public CoreoDidaticaResponse buscar(Long coreoid, Long turmaid, long professorID) {
		Turma turma = turmaRepo.findById(turmaid)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Turma não foi encontrada."));

		if (turma.getProfessor().getId().equals(professorID)) {
			CoreoDidatica didatica = repositorio.findByIdAndTurmaproprietaria(coreoid, turma)
					.orElseThrow(() -> new EntidadeNaoEncontradaException("Coreografia não foi encontrada."));

			return didatica.toResponse();
		} else {
			CoreoDidatica didatica = repositorio.findByIdAndTurmaproprietariaAndPermissaoacesso(coreoid, turma, true)
					.orElseThrow(() -> new EntidadeNaoEncontradaException("Coreografia não foi encontrada."));

			return didatica.toResponse();
		}

	}

}
