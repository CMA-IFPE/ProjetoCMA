package com.ifpe.projetoCMA.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ifpe.projetoCMA.controller.dto.AspectosDTO;
import com.ifpe.projetoCMA.controller.dto.MaterialDTO;
import com.ifpe.projetoCMA.controller.dto.MomentoDTO;
import com.ifpe.projetoCMA.controller.dto.PlataformaDTO;
import com.ifpe.projetoCMA.controller.dto.RecursosIndividuaDTO;
import com.ifpe.projetoCMA.controller.dto.request.CoreoDidaticaRequest;
import com.ifpe.projetoCMA.controller.dto.response.CoreoDidaticaResponse;
import com.ifpe.projetoCMA.service.CoreoDidaticaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("turma/{turmaid}/didatica")
public class CoreografiaDidaticaController {


	@Autowired
	public CoreoDidaticaService service;

	public CoreografiaDidaticaController() {
	}
	
	
	@Operation(summary = "criar nova coreografia didatica.", description = "O professor de uma certa turma pode criar a coreografia didatica para essa turma.")
	@ApiResponse(responseCode = "200", description = "criação bem sucedido")
	@ApiResponse(responseCode = "404", description = "Professor ou turma não encontradas")
	@ApiResponse(responseCode = "422", description = "Professor não é o dono da turma.")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@PostMapping("/criar")
	public ResponseEntity<CoreoDidaticaResponse> criarCoreografia(@PathVariable Long turmaid,
			JwtAuthenticationToken token, @RequestBody CoreoDidaticaRequest request) {

		CoreoDidaticaResponse response = service.criar(turmaid, request, Long.parseLong(token.getName()));

		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Altera as informaçoes de uma coreografia didatica.", description = "O professor de uma certa turma pode editar as informações de coreografia didatica em uma certa turma.")
	@ApiResponse(responseCode = "200", description = "alteração bem sucedido")
	@ApiResponse(responseCode = "404", description = "Coreografia didatica não encontrada.")
	@ApiResponse(responseCode = "422", description = "Professor não é o dono da coreografia e a turma não é a turma ao qual a coreografia pertence..")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@PutMapping("/alterar/{didaticaId}")
	public ResponseEntity<CoreoDidaticaResponse> AlterarCoreografia(@PathVariable Long turmaid,
			@PathVariable Long didaticaId, JwtAuthenticationToken token, @RequestBody CoreoDidaticaRequest request) {

		CoreoDidaticaResponse response = service.alterar(turmaid, didaticaId, request, Long.parseLong(token.getName()));

		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Exclui uma coreografia didatica.", description = "O professor de uma certa turma pode excluir uma coreografia didatica em uma certa turma.")
	@ApiResponse(responseCode = "200", description = "Exclusão bem sucedido")
	@ApiResponse(responseCode = "404", description = "Coreografia didatica não encontrada.")
	@ApiResponse(responseCode = "422", description = "Professor não é o dono da coreografia e a turma não é a turma ao qual a coreografia pertence..")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@DeleteMapping("/deletar/{didaticaId}")
	public ResponseEntity<Void> deletarCoreografia(@PathVariable Long turmaid, @PathVariable Long didaticaId,
			JwtAuthenticationToken token) {

		service.deletar(turmaid, didaticaId, Long.parseLong(token.getName()));

		return ResponseEntity.ok().body(null);
	}

	@Operation(summary = "Anexar uma lista de materiais.", description = "O professor de uma certa turma pode anexar novos materiais a uma coreografia didatica em uma certa turma.")
	@ApiResponse(responseCode = "200", description = "anexação bem sucedido")
	@ApiResponse(responseCode = "404", description = "Coreografia didatica não encontrada.")
	@ApiResponse(responseCode = "422", description = "Professor não é o dono da coreografia e a turma não é a turma ao qual a coreografia pertence..")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@PutMapping("/anexar/{didaticaId}/materiais")
	public ResponseEntity<CoreoDidaticaResponse> anexarMateriais(@PathVariable Long turmaid,
			@PathVariable Long didaticaId, JwtAuthenticationToken token, @RequestBody List<MaterialDTO> request) {

		CoreoDidaticaResponse response = service.anexarMateriais(turmaid, didaticaId, request,
				Long.parseLong(token.getName()));

		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Anexar uma lista de plataformas digitais.", description = "O professor de uma certa turma pode anexar novas plataformas digitais a uma coreografia didatica em uma certa turma.")
	@ApiResponse(responseCode = "200", description = "anexação bem sucedido")
	@ApiResponse(responseCode = "404", description = "Coreografia didatica não encontrada.")
	@ApiResponse(responseCode = "422", description = "Professor não é o dono da coreografia e a turma não é a turma ao qual a coreografia pertence..")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@PutMapping("/anexar/{didaticaId}/plataforma")
	public ResponseEntity<CoreoDidaticaResponse> anexarPlataforma(@PathVariable Long turmaid,
			@PathVariable Long didaticaId, JwtAuthenticationToken token, @RequestBody List<PlataformaDTO> request) {

		CoreoDidaticaResponse response = service.anexarPlataforma(turmaid, didaticaId, request,
				Long.parseLong(token.getName()));

		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Anexar uma lista de momentos.", description = "O professor de uma certa turma pode anexar novos momentos a uma coreografia didatica em uma certa turma.")
	@ApiResponse(responseCode = "200", description = "anexação bem sucedido")
	@ApiResponse(responseCode = "404", description = "Coreografia didatica não encontrada.")
	@ApiResponse(responseCode = "422", description = "Professor não é o dono da coreografia e a turma não é a turma ao qual a coreografia pertence..")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@PutMapping("/anexar/{didaticaId}/momento")
	public ResponseEntity<CoreoDidaticaResponse> anexarMomento(@PathVariable Long turmaid,
			@PathVariable Long didaticaId, JwtAuthenticationToken token, @RequestBody List<MomentoDTO> request) {

		CoreoDidaticaResponse response = service.anexarMomento(turmaid, didaticaId, request,
				Long.parseLong(token.getName()));

		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Anexar uma lista de Recursos individua.", description = "O professor de uma certa turma pode anexar novos Recursos individua a uma coreografia didatica em uma certa turma.")
	@ApiResponse(responseCode = "200", description = "anexação bem sucedido")
	@ApiResponse(responseCode = "404", description = "Coreografia didatica não encontrada.")
	@ApiResponse(responseCode = "422", description = "Professor não é o dono da coreografia e a turma não é a turma ao qual a coreografia pertence..")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@PutMapping("/anexar/{didaticaId}/Recursos/individua")
	public ResponseEntity<CoreoDidaticaResponse> anexarRecursosIndividua(@PathVariable Long turmaid,
			@PathVariable Long didaticaId, JwtAuthenticationToken token,
			@RequestBody List<RecursosIndividuaDTO> request) {

		CoreoDidaticaResponse response = service.anexarRecursosIndividua(turmaid, didaticaId, request,
				Long.parseLong(token.getName()));

		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Anexar uma lista de Aspectos.", description = "O professor de uma certa turma pode anexar novos Aspectos a uma coreografia didatica em uma certa turma.")
	@ApiResponse(responseCode = "200", description = "anexação bem sucedido")
	@ApiResponse(responseCode = "404", description = "Coreografia didatica não encontrada.")
	@ApiResponse(responseCode = "422", description = "Professor não é o dono da coreografia e a turma não é a turma ao qual a coreografia pertence..")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@PutMapping("/anexar/{didaticaId}/Aspectos")
	public ResponseEntity<CoreoDidaticaResponse> anexarAspectos(@PathVariable Long turmaid,
			@PathVariable Long didaticaId, JwtAuthenticationToken token, @RequestBody List<AspectosDTO> request) {

		CoreoDidaticaResponse response = service.anexarAspectos(turmaid, didaticaId, request,
				Long.parseLong(token.getName()));

		return ResponseEntity.ok(response);
	}

	@Operation(summary = "Permitir ou negar acesso de alunos a coreografia didatica.", description = "O professor de uma certa turma pode permitir acesso a coreografia didatica nessa mesma turma.")
	@ApiResponse(responseCode = "200", description = "operação bem sucedido")
	@ApiResponse(responseCode = "404", description = "Coreografia didatica não encontrada.")
	@ApiResponse(responseCode = "422", description = "Professor não é o dono da coreografia e a turma não é a turma ao qual a coreografia pertence..")
	@PreAuthorize("hasAuthority('SCOPE_professor')")
	@PutMapping("/permitir/acesso/{didaticaId}")
	public ResponseEntity<Void> permitirCoreografia(@PathVariable Long turmaid, @PathVariable Long didaticaId, JwtAuthenticationToken token) {

		service.permitirCoreografia(turmaid, didaticaId, Long.parseLong(token.getName()));

		return ResponseEntity.ok().body(null);
	}

	@Operation(summary = "Listar todas as coreografias didaticas de uma turma ", description = "caso a coreografia esteja visivel o aluno tera acesso a ela.")
	@ApiResponse(responseCode = "200", description = "operação bem sucedido")
	@GetMapping(value = "/listar")
	public ResponseEntity<Page<CoreoDidaticaResponse>> listar(
			@RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
			@RequestParam(value = "linhas", defaultValue = "10") Integer linhas,
			@RequestParam(value = "ordarPor", defaultValue = "dataCricao") String ordarPor,
			@RequestParam(value = "ordem", defaultValue = "DESC") String ordem,
			@PathVariable Long turmaid, JwtAuthenticationToken token) {

		PageRequest pagi = PageRequest.of(pagina, linhas, Direction.valueOf(ordem), ordarPor);

		Page<CoreoDidaticaResponse> response = service.listar(turmaid, Long.parseLong(token.getName()), pagi);

		return ResponseEntity.ok(response);
	}
	
	@ApiResponse(responseCode = "200", description = "operação bem sucedido")
	@ApiResponse(responseCode = "404", description = "operação bem sucedido")
	@GetMapping(value = "/buscar/{coreoId}")
	public ResponseEntity<CoreoDidaticaResponse> buscarCireigrafia(
			@PathVariable Long turmaid,@PathVariable Long coreoId, JwtAuthenticationToken token) {


		CoreoDidaticaResponse response = service.buscar(coreoId, turmaid, Long.parseLong(token.getName()));

		return ResponseEntity.ok(response);
	}

}
