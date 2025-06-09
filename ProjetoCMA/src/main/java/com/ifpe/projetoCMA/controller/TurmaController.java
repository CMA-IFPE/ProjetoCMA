package com.ifpe.projetoCMA.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ifpe.projetoCMA.controller.dto.request.TurmaRequest;
import com.ifpe.projetoCMA.controller.dto.response.AlunoResponse;
import com.ifpe.projetoCMA.controller.dto.response.TurmaResponse;
import com.ifpe.projetoCMA.service.ExtratorId;
import com.ifpe.projetoCMA.service.TurmaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@CrossOrigin(origins = "${url.do.cliente}")
@RequestMapping(value = "api/v1/turma")
public class TurmaController {

	
	@Autowired
	private TurmaService turmaService;
	
	
	@Operation(summary = "criar uma nova turma", description = "cria uma nova turma contanto que não exista nenhuma com o mesmo nome. turmas só podem ser criadas por contas de professores.")
	@ApiResponse(responseCode = "200", description = "criação bem sucedido")
	@ApiResponse(responseCode = "403", description = "Requisição rejeitada pois o usuario não é um professor")
	@ApiResponse(responseCode = "404", description = "dados do professor não foram encontrados.")
	@ApiResponse(responseCode = "422", description = "Varios motivos: nome fornecido branco ou nulo; Turma com esse nome já existe.")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@PostMapping(value = "/criar")
	public ResponseEntity<TurmaResponse> criarTurma(JwtAuthenticationToken token, @RequestBody TurmaRequest request){
		
		TurmaResponse turma = turmaService.criarTurma(ExtratorId.extrair(token), request);
		
		return ResponseEntity.ok(turma);
	}
	
	@Operation(summary = "Entrar em uma turma pelo nome da turma", description = "Forneça o nome da turma para entrar na mesma, pode ser feita por qualquer um menos o professor dono da turma.")
	@ApiResponse(responseCode = "200", description = "Entrada bem sucedido")
	@ApiResponse(responseCode = "404", description = "Turma não encontrada; Aluno não encontrado.")
	@ApiResponse(responseCode = "422", description = "Varios motivos: Nome da turma não pode ser branco ou nulo; Professor não pode entrar como aluno na prorpia turma; Alunos expulsos não podem entrar novamente; Aluno que já está na turma não pode entrar novamente; Falha ao adicionar usuario na turma por seu objeto constar dentro do Set de alunos oque não deveria acontecer.")
	@PostMapping(value = "/entrar")
	public ResponseEntity<TurmaResponse> entrarPeloNome(JwtAuthenticationToken token, @RequestBody TurmaRequest request){
		
		TurmaResponse turma = turmaService.EntrarPeloNome(ExtratorId.extrair(token), request);
		
		return ResponseEntity.ok(turma);
	}
	
	@Operation(summary = "Entrar em uma turma pelo ID da turma", description = "Forneça o ID da turma para entrar na mesma, pode ser feita por qualquer um menos o professor dono da turma.")
	@ApiResponse(responseCode = "200", description = "Entrada bem sucedido")
	@ApiResponse(responseCode = "404", description = "Turma não encontrada; Aluno não encontrado.")
	@ApiResponse(responseCode = "422", description = "Varios motivos: Nome da turma não pode ser branco ou nulo; Professor não pode entrar como aluno na prorpia turma; Alunos expulsos não podem entrar novamente; Aluno que já está na turma não pode entrar novamente; Falha ao adicionar usuario na turma por seu objeto constar dentro do Set de alunos oque não deveria acontecer.")
	@PostMapping(value = "/entrar/{turma}")
	public ResponseEntity<TurmaResponse> entrarPeloId(JwtAuthenticationToken token, @PathVariable Long turma){
		
		TurmaResponse response = turmaService.EntrarPeloID(ExtratorId.extrair(token), turma);
		
		return ResponseEntity.ok(response);
	}
	
	@Operation(summary = "Expulsar um aluno da turma", description = "Forneça ID da sua turma e de um aluno que faz parte dela para poder expulsa-lo, restrito ao professor dono da turma.")
	@ApiResponse(responseCode = "200", description = "Expulsão bem sucedido")
	@ApiResponse(responseCode = "403", description = "Requisição rejeitada pois o usuario não é um professor")
	@ApiResponse(responseCode = "404", description = "Turma não encontrada; Aluno não encontrado; Professor não encontrado")
	@ApiResponse(responseCode = "422", description = "Varios motivos: Professor não pode expulsar a si mesmo; Professor não é o titular da turma; Não é possivel expulsar um aluno que não faz parte da turma; Aluno expulso não pode ser expulso novamente; Aluno não foi encontrado durante a expulsão; Falha ao adicionar a turma na lista de turmas restritas do aluno expulso.")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@PostMapping(value = "/{turma}/expulsar/{aluno}")
	public ResponseEntity<Void> expulsar(JwtAuthenticationToken token, @PathVariable Long turma, @PathVariable Long aluno){
		
		turmaService.ExpulsarAluno(ExtratorId.extrair(token), turma, aluno);
		
		return ResponseEntity.ok().build();
	}
	
	@Operation(summary = "Excluir  uma turma pelo ID da turma", description = "Forneça o ID da turma e a senha do usuario para excluir a turma, restrito a professores.")
	@ApiResponse(responseCode = "200", description = "Entrada bem sucedido")
	@ApiResponse(responseCode = "403", description = "Requisição rejeitada pois o usuario não é um professor")
	@ApiResponse(responseCode = "404", description = "Turma não encontrada; Professor não encontrado.")
	@ApiResponse(responseCode = "422", description = "Varios motivos: Só o professor titular pode excluir a turma; Senha incorreta.")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@DeleteMapping(value = "/{turma}")
	public ResponseEntity<Void> excluir(JwtAuthenticationToken token, @PathVariable Long turma, @RequestBody String senha){
		
		turmaService.ExcluirTurma(ExtratorId.extrair(token), turma, senha);
		
		return ResponseEntity.ok().build();
	}
	
	@Operation(summary = "Sair de uma turma pelo ID da turma", description = "Forneça o ID da turma e a senha do usuario para excluir a turma, restrito a professores.")
	@ApiResponse(responseCode = "200", description = "retirada bem sucedido")
	@ApiResponse(responseCode = "404", description = "Turma não encontrada; Aluno não encontrado.")
	@ApiResponse(responseCode = "422", description = "Varios motivos: PRofessor não pode sair da prorpia turma; Aluno que não faz parte da turma não pode sair dela; Senha incorreta;")
	@DeleteMapping(value = "/{turma}/sair")
	public ResponseEntity<Void> sair(JwtAuthenticationToken token, @PathVariable Long turma,  @RequestBody String senha){
		
		turmaService.sairTurma(ExtratorId.extrair(token), turma, senha);
		
		return ResponseEntity.ok().build();
	}

	@Operation(summary = "Conseguir lista paginada de Turmas em que se é aluno", description = "Conseguir lista paginada de Turmas em que se é aluno")
	@ApiResponse(responseCode = "200", description = "operação bem sucedido")
	@ApiResponse(responseCode = "404", description = "Usuario não encontrado")
	@GetMapping(value = "/")
	public ResponseEntity<Page<TurmaResponse>> RetornaTurmaAluno(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordarPor", defaultValue = "nome") String ordarPor,
			@RequestParam(value = "ordem", defaultValue = "ASC") String ordem,
			JwtAuthenticationToken token){
		
		PageRequest pagi = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);

		Page<TurmaResponse> resultado = turmaService.retornarTurmaAluno(ExtratorId.extrair(token), pagi);

		return ResponseEntity.ok(resultado);
	}
	
	@Operation(summary = "Conseguir lista paginada de Turmas em que se é Professor", description = "Conseguir lista paginada de Turmas em que se é professor")
	@ApiResponse(responseCode = "200", description = "operação bem sucedido")
	@ApiResponse(responseCode = "403", description = "Requisição rejeitada pois o usuario não é um professor")
	@ApiResponse(responseCode = "404", description = "Usuario não encontrado")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@GetMapping(value = "/minhasturmas")
	public ResponseEntity<Page<TurmaResponse>> RetornaTurmaProfessor(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordarPor", defaultValue = "nome") String ordarPor,
			@RequestParam(value = "ordem", defaultValue = "ASC") String ordem,
			JwtAuthenticationToken token){
		
		PageRequest pagi = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);

		Page<TurmaResponse> resultado = turmaService.retornarTurmaProfessor(ExtratorId.extrair(token), pagi);

		return ResponseEntity.ok(resultado);
	}

	@Operation(summary = "Conseguir lista paginada de Turmas do qual o aluno foi expulso", description = "Conseguir lista paginada de Turmas  do qual o aluno foi expulso")
	@ApiResponse(responseCode = "200", description = "operação bem sucedido")
	@ApiResponse(responseCode = "404", description = "Usuario não encontrado")
	@GetMapping(value = "/restritas")
	public ResponseEntity<Page<TurmaResponse>> RetornaTurmaRestritas(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordarPor", defaultValue = "nome") String ordarPor,
			@RequestParam(value = "ordem", defaultValue = "ASC") String ordem,
			JwtAuthenticationToken token){
		
		PageRequest pagi = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);

		Page<TurmaResponse> resultado = turmaService.retornarTurmaRestritas(ExtratorId.extrair(token), pagi);

		return ResponseEntity.ok(resultado);
	}
	
	@Operation(summary = "Conseguir lista paginada de alunos de uma certa turma", description = "Conseguir lista paginada de alunos de uma certa turma")
	@ApiResponse(responseCode = "200", description = "operação bem sucedido")
	@ApiResponse(responseCode = "403", description = "Requisição rejeitada pois o usuario não é um professor")
	@ApiResponse(responseCode = "404", description = "Usuario não encontrado")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@GetMapping(value = "/{turma}/alunos")
	public ResponseEntity<Page<AlunoResponse>> RetornaAlunos(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordarPor", defaultValue = "nome") String ordarPor,
			@RequestParam(value = "ordem", defaultValue = "ASC") String ordem,
			JwtAuthenticationToken token, @PathVariable Long turma){
		
		PageRequest pagi = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);

		Page<AlunoResponse> resultado = turmaService.retornarAlunos(ExtratorId.extrair(token), turma, pagi);

		return ResponseEntity.ok(resultado);
	}
	
	@Operation(summary = "Conseguir lista paginada de alunos expulsos de uma certa turma", description = "Conseguir lista paginada de alunos expulsos de uma certa turma")
	@ApiResponse(responseCode = "200", description = "operação bem sucedido")
	@ApiResponse(responseCode = "403", description = "Requisição rejeitada pois o usuario não é um professor")
	@ApiResponse(responseCode = "404", description = "Usuario não encontrado")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@GetMapping(value = "/{turma}/alunos/expulsos")
	public ResponseEntity<Page<AlunoResponse>> RetornaAlunosExpulsos(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordarPor", defaultValue = "nome") String ordarPor,
			@RequestParam(value = "ordem", defaultValue = "ASC") String ordem,
			JwtAuthenticationToken token, @PathVariable Long turma){
		
		PageRequest pagi = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);

		Page<AlunoResponse> resultado = turmaService.retornarAlunos(ExtratorId.extrair(token), turma, pagi);

		return ResponseEntity.ok(resultado);
	}

	
}
