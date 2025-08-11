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
import com.ifpe.projetoCMA.entity.Coreografia;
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
	public TurmaResponse criarTurma(Long professorID, TurmaRequest dadosRequeridos) {

		// Validar dados da turma
		if (dadosRequeridos.nome() == null || dadosRequeridos.nome().isBlank() == true)
			throw new OperacaoNaoPermitidaException("Nome da turma não pode ser nulo");

		Boolean turmaExiste = turmaRepo.findByNome(dadosRequeridos.nome()).isPresent();

		if (turmaExiste == true)
			throw new OperacaoNaoPermitidaException("Turma com este nome já existe, tente um nome diferente");

		// Resgatar usuario do professor da turma.
		Usuario professor = userRepo.findById(professorID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um Usuario com este ID, algo deu errado."));

		Turma novaTurma = new Turma(professor, dadosRequeridos.nome());

		professor.getTurmasCProfessor().add(novaTurma);

		// salvando nova turma

		novaTurma = turmaRepo.save(novaTurma);

		return new TurmaResponse(novaTurma.getId(), novaTurma.getNome(), novaTurma.getProfessor().getNome());
	}

	@Transactional
	public TurmaResponse EntrarPeloNome(Long usuarioID, TurmaRequest dadosRequeridos) {

		// Validar dados da turma
		if (dadosRequeridos.nome() == null || dadosRequeridos.nome().isBlank() == true)
			throw new OperacaoNaoPermitidaException("Nome da turma não pode ser nulo");

		Turma entidadeTurma = turmaRepo.findByNome(dadosRequeridos.nome())
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Não existe uma turma com esse Nome"));

		// Resgatar usuario do professor da turma.
		Usuario entidadeAluno = userRepo.findById(usuarioID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um Usuario com este ID, algo deu errado."));

		if (entidadeTurma.getProfessor().equals(entidadeAluno))
			throw new OperacaoNaoPermitidaException("Um professor não pode ser aluno da sua propria turma.");

		else if (entidadeTurma.getAlunosExpulsos().contains(entidadeAluno))
			throw new OperacaoNaoPermitidaException(
					"Um Aluno que foi expulso não pode entrar nesta turma, já que ele expulso.");

		else if (entidadeTurma.getAlunos().contains(entidadeAluno))
			throw new OperacaoNaoPermitidaException("Um Aluno não pode entrar em uma turma em que ele já é aluno.");

		else if (entidadeTurma.getAlunos().add(entidadeAluno) == false)
			throw new OperacaoNaoPermitidaException(
					"Aluno não foi inserido por já está na turma, essa situação não deveria acontecer");

		entidadeAluno.getTurmasCAluno().add(entidadeTurma);

		// salvando nova turma

		entidadeTurma = turmaRepo.save(entidadeTurma);

		return new TurmaResponse(entidadeTurma.getId(), entidadeTurma.getNome(),
				entidadeTurma.getProfessor().getNome());

	}

	@Transactional
	public TurmaResponse EntrarPeloID(Long usuarioID, Long turmaID) {

		// Validar dados da turma

		Turma entidadeTurma = turmaRepo.findById(turmaID)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Não existe uma turma com esse codigo"));

		// Resgatar usuario do professor da turma.
		Usuario entidadeAluno = userRepo.findById(usuarioID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um Usuario com este ID, algo deu errado."));

		if (entidadeTurma.getProfessor().equals(entidadeAluno))
			throw new OperacaoNaoPermitidaException("Um professor não pode ser aluno da sua propria turma.");

		else if (entidadeTurma.getAlunosExpulsos().contains(entidadeAluno))
			throw new OperacaoNaoPermitidaException(
					"Um Aluno que foi expulso não pode entrar nesta turma, já que ele expulso.");

		else if (entidadeTurma.getAlunos().contains(entidadeAluno))
			throw new OperacaoNaoPermitidaException("Um Aluno não pode entrar em uma turma em que ele já é aluno.");

		else if (entidadeTurma.getAlunos().add(entidadeAluno) == false)
			throw new OperacaoNaoPermitidaException(
					"Aluno não foi inserido por já está na turma, essa situação não deveria acontecer");

		entidadeAluno.getTurmasCAluno().add(entidadeTurma);

		// salvando nova turma

		entidadeTurma = turmaRepo.save(entidadeTurma);

		return new TurmaResponse(entidadeTurma.getId(), entidadeTurma.getNome(),
				entidadeTurma.getProfessor().getNome());

	}

	@Transactional
	public void ExpulsarAluno(Long IDprofessor, Long turmaID, Long expulsoID) {

		// Validar autenticidade do professor

		if (IDprofessor == expulsoID)
			throw new OperacaoNaoPermitidaException("Professor não pode expulsar a si mesmo.");

		Turma entidadeTurma = turmaRepo.findById(turmaID)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Não existe uma turma com esse codigo"));

		Usuario professor = userRepo.findById(IDprofessor).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um professor com este ID, algo deu errado."));

		if (entidadeTurma.getProfessor().equals(professor) == false)
			throw new OperacaoNaoPermitidaException("Só o professor dono da turma pode remover alunos dela");

		// remover aluno da turma

		Usuario entidadeAluno = userRepo.findById(expulsoID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um aluno com este ID, algo deu errado."));

		if (entidadeTurma.getAlunos().contains(entidadeAluno) == false)
			throw new OperacaoNaoPermitidaException("Um Aluno não faz parte da turma, não pode ser expulso.");

		else if (entidadeTurma.getAlunos().remove(entidadeAluno) == false)
			throw new OperacaoNaoPermitidaException("Remoção do aluno falhou, o aluno não foi encontrado na turma.");

		entidadeAluno.getTurmasCAluno().remove(entidadeTurma);

		if (entidadeTurma.getAlunosExpulsos().add(entidadeAluno) == true) {
			entidadeAluno.getTurmasRestritas().add(entidadeTurma);

		} else
			throw new OperacaoNaoPermitidaException("Algo deu errado ao tentar adicionar aluno a lista de expulsos");

		// salvando nova turma

		entidadeTurma = turmaRepo.save(entidadeTurma);

	}

	@Transactional
	public void ExcluirTurma(Long IDprofessor, Long turmaID, String senha) {

		if (senha == null || senha.isBlank() == true)
			throw new OperacaoNaoPermitidaException("Senha não pode ser branca ou nula.");

		Turma entidadeTurma = turmaRepo.findById(turmaID)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Não existe uma turma com esse codigo"));

		Usuario professor = userRepo.findById(IDprofessor).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um professor com este ID, algo deu errado."));

		if (entidadeTurma.getProfessor().equals(professor) == false)
			throw new OperacaoNaoPermitidaException("Usuario não é o professor titular da turma.");

		if (codificador.matches(senha, entidadeTurma.getProfessor().getSenha()))
			turmaRepo.delete(entidadeTurma);
		else
			throw new OperacaoNaoPermitidaException("Operação negada, senha incorreta.");

	}

	@Transactional
	public void sairTurma(Long usuarioID, Long turmaID, String senha) {

		if (senha == null || senha.isBlank() == true)
			throw new OperacaoNaoPermitidaException("Senha não pode ser branca ou nula.");

		Turma entidadeTurma = turmaRepo.findById(turmaID)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Não existe uma turma com esse codigo"));

		// Resgatar usuario do professor da turma.
		Usuario entidadeAluno = userRepo.findById(usuarioID).orElseThrow(
				() -> new EntidadeNaoEncontradaException("Não existe um Usuario com este ID, algo deu errado."));

		if (entidadeTurma.getProfessor().equals(entidadeAluno) == true)
			throw new OperacaoNaoPermitidaException("Professor não pode sair da própria turma");

		if (entidadeTurma.getAlunos().contains(entidadeAluno) == false)
			throw new OperacaoNaoPermitidaException("Aluno não faz parte da turma, logicamente não pode sair dela.");

		if (codificador.matches(senha, entidadeAluno.getSenha())) {

			if (entidadeTurma.getAlunos().remove(entidadeAluno) == false)
				throw new OperacaoNaoPermitidaException(
						"Remoção do aluno falhou, o aluno não foi encontrado na turma.");

			entidadeAluno.getTurmasCAluno().remove(entidadeTurma);

			turmaRepo.save(entidadeTurma);

		} else
			throw new OperacaoNaoPermitidaException("Operação negada, senha incorreta.");

	}

	public Page<TurmaResponse> retornarTurmaAluno(Long id, PageRequest pagina) {

		Usuario usuario = resgatarUsuario(id);

		List<TurmaResponse> turmas = usuario.getTurmasCAluno().stream()
				.map(x -> new TurmaResponse(x.getId(), x.getNome(), x.getProfessor().getNome()))
				.collect(Collectors.toList());

		return paginateList(turmas, pagina);

	}

	public Page<TurmaResponse> retornarTurmaProfessor(Long id, PageRequest pagina) {

		Usuario entidadeUsuario = resgatarUsuario(id);

		List<TurmaResponse> listaTurmas = entidadeUsuario.getTurmasCProfessor().stream()
				.map(x -> new TurmaResponse(x.getId(), x.getNome(), x.getProfessor().getNome()))
				.collect(Collectors.toList());

		return paginateList(listaTurmas, pagina);

	}

	public Page<TurmaResponse> retornarTurmaRestritas(Long id, PageRequest pagina) {

		Usuario entidadeUsuario = resgatarUsuario(id);

		List<TurmaResponse> listaTurmas = entidadeUsuario.getTurmasRestritas().stream()
				.map(x -> new TurmaResponse(x.getId(), x.getNome(), x.getProfessor().getNome()))
				.collect(Collectors.toList());

		return paginateList(listaTurmas, pagina);

	}

	public Page<AlunoResponse> retornarAlunos(Long idProfessor, Long idTurma, PageRequest pagina) {

		Turma entidadeTurma = resgatarTurma(idProfessor, idTurma);
 
		List<AlunoResponse> listaAlunos = entidadeTurma.getAlunos().stream()
				.map(x -> new AlunoResponse(x.getId(), x.getNome(), checarCoreografia(entidadeTurma, x))).collect(Collectors.toList());

		return paginateList(listaAlunos, pagina);

	}

	public Page<AlunoResponse> retornarAlunosExpulsos(Long idProfessor, Long idTurma, PageRequest pagina) {

		Turma entidadeTurma = resgatarTurma(idProfessor, idTurma);

		List<AlunoResponse> listaAlunos = entidadeTurma.getAlunosExpulsos().stream()
				.map(x -> new AlunoResponse(x.getId(), x.getNome(), false)).collect(Collectors.toList());

		return paginateList(listaAlunos, pagina);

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

	private <T> Page<T> paginateList(List<T> lista, PageRequest page) {

		int começo = (int) page.getOffset();
		int fim = Math.min(começo + page.getPageSize(), lista.size());

		List<T> subList = lista.subList(começo, fim);

		return new PageImpl<>(subList, page, lista.size());
	}
	
	private Boolean checarCoreografia(Turma turma, Usuario aluno) {
		
		for(Coreografia coreo : turma.getCoreografias()) {
			if(coreo.getAutor().equals(aluno)) {
				if(coreo.getAtividades().size()>0) return true;
			}
			
		}	
		
		return false;
	}
}
