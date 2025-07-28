package com.ifpe.projetoCMA.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ifpe.projetoCMA.controller.dto.response.ComentarioResponse;
import com.ifpe.projetoCMA.entity.Comentario;
import com.ifpe.projetoCMA.entity.Coreografia;
import com.ifpe.projetoCMA.entity.Postagem;
import com.ifpe.projetoCMA.entity.Usuario;
import com.ifpe.projetoCMA.exception.responta404.EntidadeNaoEncontradaException;
import com.ifpe.projetoCMA.exception.resposta422.OperacaoNaoPermitidaException;
import com.ifpe.projetoCMA.repository.RepositorioComentario;
import com.ifpe.projetoCMA.repository.RepositorioCoreografia;
import com.ifpe.projetoCMA.repository.RepositorioPostagens;
import com.ifpe.projetoCMA.repository.RepositorioUsuarios;

@Service
public class ComentarioService {

	@Autowired
	private RepositorioComentario repositorio;

	@Autowired
	private RepositorioUsuarios userRepo;

	@Autowired
	private RepositorioCoreografia coreoRepo;

	@Autowired
	private RepositorioPostagens postRepo;

	public ComentarioService() {
	}

	public List<ComentarioResponse> ResponderComentario(Long idcomentario, String mensagem, Long idAutor) {

		if (mensagem.isBlank() || mensagem == null)
			throw new OperacaoNaoPermitidaException("Mensagem não pode ser branca ou nula");

		// criando comentario
		Comentario comentario = new Comentario();

		// recuperando comentario pai
		Comentario comentarioPai = repositorio.findById(idcomentario).orElseThrow(
				() -> new EntidadeNaoEncontradaException("O comentário pai não existe, não é possivel comentar."));

		// adicionando comentario aos comentarios filhos.
		List<Comentario> lista = comentarioPai.getComentariosfilhos();
		lista.add(comentario);
		comentarioPai.setComentariosfilhos(lista);

		// adicionando comentario pai
		comentario.setComentariopai(comentarioPai);
		comentario.setMensagem(mensagem);

		// comentando
		comentar(idAutor, comentario);

		// retornando lista atualizada
		return repositorio.findAllByComentariopai_Id(idcomentario)
				.stream()
				.map(x -> x.toResponse())
				.collect(Collectors.toList());
	}

	public List<ComentarioResponse> comentarCoreografia(Long idCoreografia, String mensagem, Long idAutor) {

		if (mensagem.isBlank() || mensagem == null)
			throw new OperacaoNaoPermitidaException("Mensagem não pode ser branca ou nula");

		// criando comentario
		Comentario comentario = new Comentario();

		// recuperando comentario pai
		Coreografia coreo = coreoRepo.findById(idCoreografia).orElseThrow(
				() -> new EntidadeNaoEncontradaException("a COREOGRAFIA	 não existe, não é possivel comentar."));

		// adicionar comentario a coreografia
		List<Comentario> lista = coreo.getComentarios();
		lista.add(comentario);
		coreo.setComentarios(lista);

		comentario.setCoreografia(coreo);
		comentario.setMensagem(mensagem);

		comentar(idAutor, comentario);

		// retornando lista atualizada
		return repositorio.findAllByCoreografia_Id(idCoreografia)
				.stream()
				.map(x -> x.toResponse())
				.collect(Collectors.toList());

	}

	public List<ComentarioResponse> comentarPostagem(Long idPostagem, String mensagem, Long idAutor) {

		if (mensagem.isBlank() || mensagem == null)
			throw new OperacaoNaoPermitidaException("Mensagem não pode ser branca ou nula");

		// criando comentario
		Comentario comentario = new Comentario();

		// recuperando comentario pai
		Postagem postagem = postRepo.findById(idPostagem).orElseThrow(
				() -> new EntidadeNaoEncontradaException("a Postagem	 não existe, não é possivel comentar."));

		// adicionar comentario a postagem
		List<Comentario> lista = postagem.getComentarios();
		lista.add(comentario);
		postagem.setComentarios(lista);

		comentario.setPostagempai(postagem);
		comentario.setMensagem(mensagem);

		comentar(idAutor, comentario);

		// retornando lista atualizada
		return repositorio.findAllByPostagempai_Id(idPostagem)
				.stream()
				.map(x -> x.toResponse())
				.collect(Collectors.toList());

	}

	private void comentar(long idAutor, Comentario comentario) {

		Usuario usuario = userRepo.findById(idAutor)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Usuario não existe, não é possivel comentar."));

		// adicionar comentario a lista do autor;
		List<Comentario> lista = usuario.getComentarios();

		lista.add(comentario);
		usuario.setComentarios(lista);

		comentario.setAutor(usuario);

		// salvando comentario
		repositorio.save(comentario);

	}

	public List<ComentarioResponse> ConsultarComentarioPostagem(Long idPostagem) {
		// TODO Auto-generated method stub
		return repositorio.findAllByPostagempai_Id(idPostagem)
				.stream()
				.map(x -> x.toResponse())
				.collect(Collectors.toList());

	}

	public List<ComentarioResponse> ConsultarComentarioComentario(Long idcomentario) {
		return repositorio.findAllByComentariopai_Id(idcomentario)
				.stream()
				.map(x -> x.toResponse())
				.collect(Collectors.toList());

	}

	public List<ComentarioResponse> ConsultarComentarioCoreografia(Long idCoreografia) {
		// TODO Auto-generated method stub
		return repositorio.findAllByCoreografia_Id(idCoreografia)
				.stream()
				.map(x -> x.toResponse())
				.collect(Collectors.toList());

	}

}
