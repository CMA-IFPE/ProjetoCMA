package com.ifpe.projetoCMA.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ifpe.projetoCMA.controller.dto.request.CoreografiaRequest;
import com.ifpe.projetoCMA.controller.dto.response.CoreografiaResponse;
import com.ifpe.projetoCMA.entity.Coreografia;
import com.ifpe.projetoCMA.entity.Turma;
import com.ifpe.projetoCMA.entity.Usuario;
import com.ifpe.projetoCMA.exception.outrasRespostas.CredenciaisInvalidasException;
import com.ifpe.projetoCMA.exception.responta404.EntidadeNaoEncontradaException;
import com.ifpe.projetoCMA.exception.resposta400.AcessoNegadoException;
import com.ifpe.projetoCMA.exception.resposta422.CamposBrancosOuNulosException;
import com.ifpe.projetoCMA.repository.RepositorioCoreografia;
import com.ifpe.projetoCMA.repository.RepositorioTurmas;
import com.ifpe.projetoCMA.repository.RepositorioUsuarios;

@Service
public class CoreografiaService {

	private RepositorioUsuarios userRepo;
	private RepositorioCoreografia coreoRepo;
	private BCryptPasswordEncoder encoder;
	@Autowired
	private RepositorioTurmas turmaRepo;
	
	public CoreografiaService(RepositorioUsuarios userRepo, RepositorioCoreografia coreoRepo, BCryptPasswordEncoder encoder) {
		super();
		this.userRepo = userRepo;
		this.coreoRepo = coreoRepo;
		this.encoder = encoder;
	}

	@Transactional
	public CoreografiaResponse criarCoreografia(Long userID, CoreografiaRequest coreo, Long turmaId) {
		
		Usuario usuario = userRepo.findById(userID).orElseThrow(( ) -> new EntidadeNaoEncontradaException("De alguma forma este usuário não existe"));
		
		Turma turma = turmaRepo.findById(turmaId).orElseThrow(( ) -> new EntidadeNaoEncontradaException("Turma não encontrada."));

		if(VerificarCampos.verificarTemCamposNulos(coreo)) throw new CamposBrancosOuNulosException("Nenhum dos campos pode ser nulo");
		
		if(coreo.nome().isBlank() ||coreo.aprendizado().isBlank() || coreo.conhecimento().isBlank() ) throw new CamposBrancosOuNulosException("Nenhum dos campos pode estar vazio ou em blanco");

		if(turma.getAlunos().contains(usuario) == false) throw new AcessoNegadoException("Aluno não faz parteda turma, não pode adicionar coreografias a ela.");
		Coreografia coreografia = new Coreografia(usuario, coreo);
		
		usuario.getCoreografias().add(coreografia);
		turma.getCoreografias().add(coreografia);
		coreografia.setTurma(turma);
		
		Coreografia response = coreoRepo.save(coreografia);
		
		return response.toresponse();
	}

	@Transactional
	public CoreografiaResponse alterarCoreografia(Long userID, CoreografiaRequest coreo, Long coreoID, Long turmaId) {
		boolean modificado = false;
		
		if(userID == null || coreoID == null)  throw new CamposBrancosOuNulosException("de alguma forma o id do usuário ou o id da coreografia chegaram nulos.");

		Coreografia coreografia = coreoRepo.findByIdAndAutor_Id(coreoID,userID).orElseThrow(( ) -> new EntidadeNaoEncontradaException("Coreografia não existe ou não pertence a esse usuário"));
		
		if(coreografia.getTurma().getId() != turmaId)  throw new AcessoNegadoException("A coreografia editada não pertence a turma referenciada pelo id: "+ turmaId+".");
		
		if(coreo.nome() != null && coreo.nome().isBlank() == false) {
			coreografia.setNome(coreo.nome());
			modificado = true;
		}
		
		if(coreo.aprendizado() != null && coreo.aprendizado().isBlank() == false) {
			coreografia.setAprendizado(coreo.aprendizado());
			modificado = true;
		}
		
		if(coreo.conhecimento() != null && coreo.conhecimento().isBlank() == false) {
			coreografia.setConhecimento(coreo.conhecimento());
			
			modificado = true;
		}
		
		if(modificado = true) coreografia = coreoRepo.save(coreografia);
			
		
		return coreografia.toresponse();
	}

	@Transactional
	public void deletarCoreografia(Long userID, String senha, Long coreoID, Long turmaId) {

	if(userID == null || coreoID == null)  throw new CamposBrancosOuNulosException("de alguma forma o id do usuário ou o id da coreografia chegaram nulos.");
		
	if(senha == null || senha.isBlank())  throw new CamposBrancosOuNulosException("Senha não pode ser nula");
	
	Coreografia coreografia = coreoRepo.findByIdAndAutor_Id(coreoID,userID).orElseThrow(( ) -> new EntidadeNaoEncontradaException("A Coreografia não existe ou não pertence a esse usuário"));

	if(coreografia.getTurma().getId() != turmaId)  throw new AcessoNegadoException("A coreografia editada não pertence a turma referenciada pelo id: "+ turmaId+".");
	
	Usuario autor = coreografia.getAutor();
	
	if(encoder.matches(senha, autor.getSenha())) coreoRepo.delete(coreografia);
	else throw new CredenciaisInvalidasException("Deleção negada, senha incorreta");
	
	}

	@Transactional(readOnly = true)
	public CoreografiaResponse consultarCoreografia(Long userID, Long coreoID) {
		
		if(userID == null || coreoID == null)  throw new CamposBrancosOuNulosException("de alguma forma o id do usuário ou o id da coreografia chegaram nulos.");

		Coreografia coreografia = coreoRepo.findByIdAndAutor_Id(coreoID,userID).orElseThrow(( ) -> new EntidadeNaoEncontradaException("Coreografia não existe ou não pertence a esse usuário"));
		
		return coreografia.toresponse();
	}
	
	@Transactional(readOnly = true)
	public CoreografiaResponse consultarCoreografiaTurma( Long coreoID, Long turmaId) {
		
		if(turmaId == null || coreoID == null)  throw new CamposBrancosOuNulosException("Id da turma ou o id da coreografia estão nulos.");

		Coreografia coreografia = coreoRepo.findByIdAndTurma_Id(coreoID,turmaId).orElseThrow(( ) -> new EntidadeNaoEncontradaException("Coreografia não existe ou não pertence a esse usuário"));
		
		return coreografia.toresponse();
	}

	@Transactional(readOnly = true)
	public Page<CoreografiaResponse> listarCoreografia(Long userID, PageRequest pagina) {

		if(userID == null)  throw new CamposBrancosOuNulosException("de alguma forma o id do usuário ou o id da coreografia chegaram nulos.");
		
		Page<Coreografia> resposta = coreoRepo.findAllByAutor_Id(userID,pagina);
		
		return resposta.map(x ->x.toresponse());
	}

	@Transactional(readOnly = true)
	public Page<CoreografiaResponse> listarCoreografiaTurma(Long professorID, PageRequest pagina,Long turmaId, Long usuarioId) {

		if(professorID == null || usuarioId == null)  throw new CamposBrancosOuNulosException("De alguma forma o id do professor chegou nulo.");
		
		turmaRepo.findByIdAndProfessor_Id(turmaId, professorID).orElseThrow(( ) -> new EntidadeNaoEncontradaException("Professor não é o professor da urma."));
		
		Page<Coreografia> resposta = coreoRepo.findAllByTurma_IdAndAutor_Id(turmaId, usuarioId,pagina);
		
		return resposta.map(x ->x.toresponse());
	}
}
