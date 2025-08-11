package com.ifpe.projetoCMA.service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ifpe.projetoCMA.controller.dto.request.CadastroRequest;
import com.ifpe.projetoCMA.controller.dto.request.LoginRequest;
import com.ifpe.projetoCMA.controller.dto.response.CadastroResponse;
import com.ifpe.projetoCMA.controller.dto.response.LoginResponse;
import com.ifpe.projetoCMA.entity.Papel;
import com.ifpe.projetoCMA.entity.Usuario;
import com.ifpe.projetoCMA.exception.responta404.EntidadeNaoEncontradaException;
import com.ifpe.projetoCMA.exception.resposta400.AcessoNegadoException;
import com.ifpe.projetoCMA.exception.resposta406.AusenciaDeDadosException;
import com.ifpe.projetoCMA.exception.resposta422.CadastroNedadoException;
import com.ifpe.projetoCMA.repository.RepositorioPapeis;
import com.ifpe.projetoCMA.repository.RepositorioUsuarios;

@Service
public class UsuarioService {

	private RepositorioUsuarios userRepo;
	private RepositorioPapeis papelRepo;
	private BCryptPasswordEncoder codSenha; // codifica a senha;
	private JwtEncoder jwtCodificador; // quem gera o token

	public UsuarioService(RepositorioUsuarios userRepo, RepositorioPapeis papelRepo,
			BCryptPasswordEncoder codificadorSenha, JwtEncoder codificador) {
		this.userRepo = userRepo;
		this.papelRepo = papelRepo;
		this.codSenha = codificadorSenha;
		this.jwtCodificador = codificador;
	}

	@Transactional()
	public CadastroResponse cadastroUsuario(CadastroRequest cadRequest) {

		// validação de atributos

		if (VerificarCampos.verificarTemCamposNulos(cadRequest))
			throw new CadastroNedadoException("Nenhum campo das informações do usuário deve ser nulo");

		if (cadRequest.nome().isBlank() || cadRequest.email().isBlank() || cadRequest.senha().isBlank()
				|| cadRequest.usuario().isBlank() || cadRequest.genero().isBlank())
			throw new CadastroNedadoException("Nenhum campo das informações do usuário pode estarem branco");

		if (userRepo.existsByNome(cadRequest.usuario()))
			throw new CadastroNedadoException("Usuario já cadastrado");

		if (userRepo.existsByEmail(cadRequest.email()))
			throw new CadastroNedadoException("Email já em uso.");

		if (VerificarCampos.validarSenha(cadRequest.senha()) == false)
			throw new CadastroNedadoException(
					"Senha muito franca, precisa de no minimo 8 digitos, 1 numero e 1 caracter especial");

		if (VerificarCampos.validarEmail(cadRequest.email()) == false)
			throw new CadastroNedadoException("Email invalido");

		// execução da criação

		Usuario entidadeUsuario = new Usuario(cadRequest);

		String senhaCodificada = codSenha.encode(cadRequest.senha());

		Papel papel;

		if (cadRequest.papel().equals("P")) {
			papel = papelRepo.findByAutoridade("professor")
					.orElseThrow(() -> new AusenciaDeDadosException("houve um problema interno"));

		}

		else if (cadRequest.papel().equals("A"))
			papel = papelRepo.findByAutoridade("aluno")
					.orElseThrow(() -> new AusenciaDeDadosException("houve um problema interno"));
		else
			throw new CadastroNedadoException(
					"A variavel papel deve ser preenchida com P para representar um Professor e A para representar um Aluno");

		papel.addUsuario(entidadeUsuario);

		entidadeUsuario.addPapel(papel);

		entidadeUsuario.setSenha(senhaCodificada);

		Usuario usuarioSalvo = userRepo.save(entidadeUsuario);

		String data = usuarioSalvo.formatarData();

		CadastroResponse response = new CadastroResponse(usuarioSalvo.getUsuario(), "Usuario foi salvo com sucesso",
				data, usuarioSalvo.getGenero(), usuarioSalvo.getPapeis().toString());

		return response;

	}

	@Transactional(readOnly = true)
	public LoginResponse Login(LoginRequest dadosRequeridos) {

		if (VerificarCampos.verificarTemCamposNulos(dadosRequeridos))
			throw new AcessoNegadoException("Nenhum campo da requisição de login deve ser nulo");

		if (dadosRequeridos.senha().isBlank() || dadosRequeridos.usuario().isBlank())
			throw new AcessoNegadoException("Nenhum campo da requisição de login pode estar vazio");

		Usuario entidadeUsuario = userRepo.findByUsuario(dadosRequeridos.usuario())
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Usuario não foi encontrado"));
		;

		if (codSenha.matches(dadosRequeridos.senha(), entidadeUsuario.getSenha()))
			return gerarToken(entidadeUsuario);
		else {
			throw new AcessoNegadoException("Não foi possivelfazer login.");
		}

	}

	@Transactional(readOnly = true)
	public List<CadastroResponse> ListarUsuarios() {

		return userRepo.findAll().stream().map(x -> new CadastroResponse(x.getUsuario(), "usuario", x.formatarData(),
				x.getGenero(), x.getPapeis().toString())).collect(Collectors.toList());
	}

	public LoginResponse gerarToken(Usuario usuario) {

		Instant now = Instant.now();
		Long expiresIn = 3000L;

		var scopes = usuario.getPapeis().stream().map(papel -> papel.toString()).collect(Collectors.joining(" "));

		var claims = JwtClaimsSet.builder().issuer("ProjetoCMA").subject(usuario.getId().toString())
				.expiresAt(now.plusSeconds(expiresIn)).claim("scope", scopes).build();

		var jwt = jwtCodificador.encode(JwtEncoderParameters.from(claims)).getTokenValue();

		List<String> papeis = usuario.getPapeis().stream().map(x -> x.toString()).toList();

		return new LoginResponse(jwt, expiresIn, papeis);

	}

}
