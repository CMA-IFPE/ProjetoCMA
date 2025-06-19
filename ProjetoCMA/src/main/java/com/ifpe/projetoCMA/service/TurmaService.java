package com.ifpe.projetoCMA.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ifpe.projetoCMA.controller.dto.request.TurmaRequest;
import com.ifpe.projetoCMA.controller.dto.response.AlunoResponse;
import com.ifpe.projetoCMA.controller.dto.response.TurmaResponse;
import com.ifpe.projetoCMA.entity.Turma;
import com.ifpe.projetoCMA.entity.Usuario;
import com.ifpe.projetoCMA.exception.responta404.EntidadeNaoEncontradaException;
import com.ifpe.projetoCMA.exception.resposta422.OperacaoNaoPermitidaException;
import com.ifpe.projetoCMA.repository.RepositorioTurmas;
import com.ifpe.projetoCMA.repository.RepositorioUsuarios;

@Service
public class TurmaService {

	@Autowired
	RepositorioTurmas turmaRepo;

	@Autowired
	RepositorioUsuarios userRepo;
	
	@Autowired
	BCryptPasswordEncoder codificador;

	TurmaService() {

	}
	@Transactional
	public TurmaResponse criarTurma(Long professorID, TurmaRequest request) {

		// Validar dados da turma
		if (request.nome() == null || request.nome().isBlank() == true)
			throw new OperacaoNaoPermitidaException("Nome da turma não pode ser nulo");

		Boolean turmaExiste = turmaRepo.findByNome(request.nome()).isPresent();

		if (turmaExiste == true)
			throw new OperacaoNaoPermitidaException("Turma com este nome já existe, tente um nome diferente");

		// Resgatar usuario do professor da turma.
		Usuario profe = userRepo.findById(professorID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um Usuario com este ID, algo deu errado."));

		Turma novaTurma = new Turma(profe, request.nome());

		profe.getTurmasCProfessor().add(novaTurma);

		// salvando nova turma

		novaTurma = turmaRepo.save(novaTurma);

		return new TurmaResponse(novaTurma.getId(), novaTurma.getNome(), novaTurma.getProfessor().getNome());
	}

	@Transactional
	public TurmaResponse EntrarPeloNome(Long usuarioID, TurmaRequest request) {

		// Validar dados da turma
		if (request.nome() == null || request.nome().isBlank() == true)
			throw new OperacaoNaoPermitidaException("Nome da turma não pode ser nulo");

		Turma turma = turmaRepo.findByNome(request.nome())
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Não existe uma turma com esse Nome"));

		// Resgatar usuario do professor da turma.
		Usuario aluno = userRepo.findById(usuarioID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um Usuario com este ID, algo deu errado."));

		if (turma.getProfessor().equals(aluno))
			throw new OperacaoNaoPermitidaException("Um professor não pode ser aluno da sua propria turma.");
		
		else if (turma.getAlunosExpulsos().contains(aluno))
			throw new OperacaoNaoPermitidaException("Um Aluno que foi expulso não pode entrar nesta turma, já que ele expulso.");
		
		else if (turma.getAlunos().contains(aluno))
			throw new OperacaoNaoPermitidaException("Um Aluno não pode entrar em uma turma em que ele já é aluno.");
		
		else if (turma.getAlunos().add(aluno) == false)
			throw new OperacaoNaoPermitidaException(
					"Aluno não foi inserido por já está na turma, essa situação não deveria acontecer");

		aluno.getTurmasCAluno().add(turma);

		// salvando nova turma

		turma = turmaRepo.save(turma);

		return new TurmaResponse(turma.getId(), turma.getNome(), turma.getProfessor().getNome());

	}

	@Transactional
	public TurmaResponse EntrarPeloID(Long usuarioID, Long turmaID) {

		// Validar dados da turma

		Turma turma = turmaRepo.findById(turmaID)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Não existe uma turma com esse codigo"));

		// Resgatar usuario do professor da turma.
		Usuario aluno = userRepo.findById(usuarioID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um Usuario com este ID, algo deu errado."));

		if (turma.getProfessor().equals(aluno))
			throw new OperacaoNaoPermitidaException("Um professor não pode ser aluno da sua propria turma.");
		
		else if (turma.getAlunosExpulsos().contains(aluno))
			throw new OperacaoNaoPermitidaException("Um Aluno que foi expulso não pode entrar nesta turma, já que ele expulso.");
		
		else if (turma.getAlunos().contains(aluno))
			throw new OperacaoNaoPermitidaException("Um Aluno não pode entrar em uma turma em que ele já é aluno.");
		
		else if (turma.getAlunos().add(aluno) == false)
			throw new OperacaoNaoPermitidaException(
					"Aluno não foi inserido por já está na turma, essa situação não deveria acontecer");

		aluno.getTurmasCAluno().add(turma);

		// salvando nova turma

		turma = turmaRepo.save(turma);

		return new TurmaResponse(turma.getId(), turma.getNome(), turma.getProfessor().getNome());

	}

	@Transactional
	public void ExpulsarAluno(Long IDprofessor, Long turmaID, Long expulsoID) {

		// Validar autenticidade do professor

		if (IDprofessor == expulsoID)
			throw new OperacaoNaoPermitidaException("Professor não pode expulsar a si mesmo.");

		Turma turma = turmaRepo.findById(turmaID)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Não existe uma turma com esse codigo"));

		Usuario profe = userRepo.findById(IDprofessor).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um professor com este ID, algo deu errado."));

		if (turma.getProfessor().equals(profe) == false)
			throw new OperacaoNaoPermitidaException("Só o professor dono da turma pode remover alunos dela");

		// remover aluno da turma

		Usuario aluno = userRepo.findById(expulsoID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um aluno com este ID, algo deu errado."));

		
		if (turma.getAlunos().contains(aluno) == false)
			throw new OperacaoNaoPermitidaException("Um Aluno não faz parte da turma, não pode ser expulso.");

		else if (turma.getAlunos().remove(aluno) == false)
			throw new OperacaoNaoPermitidaException("Remoção do aluno falhou, o aluno não foi encontrado na turma.");

		aluno.getTurmasCAluno().remove(aluno);

		if (turma.getAlunosExpulsos().add(aluno) == true) {
			aluno.getTurmasRestritas().add(turma);

		} else
			throw new OperacaoNaoPermitidaException("Algo deu errado ao tentar adicionar aluno a lista de expulsos");

		// salvando nova turma

		turma = turmaRepo.save(turma);

	}

	@Transactional
	public void ExcluirTurma(Long IDprofessor, Long turmaID, String senha) {
		
		if(senha == null || senha.isBlank() ==true) throw new OperacaoNaoPermitidaException("Senha não pode ser branca ou nula.");

		
		Turma turma = turmaRepo.findById(turmaID)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Não existe uma turma com esse codigo"));

		Usuario profe = userRepo.findById(IDprofessor).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um professor com este ID, algo deu errado."));

		if (turma.getProfessor().equals(profe) == false)
			throw new OperacaoNaoPermitidaException("Usuario não é o professor titular da turma.");

		
		if(codificador.matches(senha, turma.getProfessor().getSenha())) turmaRepo.delete(turma);
		else throw new OperacaoNaoPermitidaException("Operação negada, senha incorreta.");

		
	}

	@Transactional
	public void sairTurma(Long usuarioID, Long turmaID, String senha) {
		
		if(senha == null || senha.isBlank() ==true) throw new OperacaoNaoPermitidaException("Senha não pode ser branca ou nula.");

		
		Turma turma = turmaRepo.findById(turmaID)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Não existe uma turma com esse codigo"));

		// Resgatar usuario do professor da turma.
		Usuario aluno = userRepo.findById(usuarioID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um Usuario com este ID, algo deu errado."));

		
		if (turma.getProfessor().equals(aluno) == true)
			throw new OperacaoNaoPermitidaException("Professor não pode sair da própria turma");

		if (turma.getAlunos().contains(aluno) == false)
			throw new OperacaoNaoPermitidaException("Aluno não faz parte da turma, logicamente não pode sair dela.");
		
		if(codificador.matches(senha, aluno.getSenha())) {
			
			if (turma.getAlunos().remove(aluno) == false)
				throw new OperacaoNaoPermitidaException("Remoção do aluno falhou, o aluno não foi encontrado na turma.");

				aluno.getTurmasCAluno().remove(aluno);
				
				turmaRepo.save(turma);
				
			
		}
		else throw new OperacaoNaoPermitidaException("Operação negada, senha incorreta.");

	}


	
	
	public Page<TurmaResponse> retornarTurmaAluno(Long id, PageRequest pagina){
		
		Usuario usuario = resgatarUsuario(id);

		List<TurmaResponse> turmas = usuario.getTurmasCAluno()
				.stream()
				.map(x -> new TurmaResponse(x.getId(), x.getNome(), x.getProfessor().getNome()))
				.collect(Collectors.toList());

		return  paginateList(turmas, pagina);

	}
	
	
	public Page<TurmaResponse> retornarTurmaProfessor(Long id, PageRequest pagina){
		
		Usuario usuario = resgatarUsuario(id);

		List<TurmaResponse> turmas = usuario.getTurmasCProfessor()
				.stream()
				.map(x -> new TurmaResponse(x.getId(), x.getNome(), x.getProfessor().getNome()))
				.collect(Collectors.toList());

		return  paginateList(turmas, pagina);

	}
	
	
	public Page<TurmaResponse> retornarTurmaRestritas(Long id, PageRequest pagina){
		
		Usuario usuario = resgatarUsuario(id);
						
		List<TurmaResponse> turmas = usuario.getTurmasRestritas()
				.stream()
				.map(x -> new TurmaResponse(x.getId(), x.getNome(), x.getProfessor().getNome()))
				.collect(Collectors.toList());

		return  paginateList(turmas, pagina);

	}
	
	public Page<AlunoResponse> retornarAlunos(Long idProfessor, Long idTurma, PageRequest pagina){
		
		Turma turma = resgatarTurma( idProfessor,  idTurma);
						
		List<AlunoResponse> alunos = turma.getAlunos()
				.stream()
				.map(x -> new AlunoResponse(x.getId(), x.getNome()))
				.collect(Collectors.toList());

		return  paginateList(alunos, pagina);

	}
	
	public Page<AlunoResponse> retornarAlunosExpulsos(Long idProfessor, Long idTurma, PageRequest pagina){
		
		Turma turma = resgatarTurma( idProfessor,  idTurma);
						
		List<AlunoResponse> alunos = turma.getAlunosExpulsos()
				.stream()
				.map(x -> new AlunoResponse(x.getId(), x.getNome()))
				.collect(Collectors.toList());

		return  paginateList(alunos, pagina);

	}
	
	@Transactional(readOnly = true)
	private Usuario resgatarUsuario(Long id) {

		Usuario usuario = userRepo.findById(id).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um professor com este ID, algo deu errado."));

		return usuario;
	}
	
	@Transactional(readOnly = true)
	private Turma resgatarTurma(Long idProfessor, Long idTurma) {

		Turma turma = turmaRepo.findByIdAndProfessor_Id(idTurma, idProfessor).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um professor com este ID, algo deu errado."));

		return turma;
	}
	
	private <T> Page<T> paginateList(List<T> lista,PageRequest page) {

	        int começo = (int) page.getOffset();
	        int fim = Math.min(começo + page.getPageSize(), lista.size());
	        
	        List<T> subList = lista.subList(começo, fim);

	        return new PageImpl<>(subList, page, lista.size());
	    }
}
