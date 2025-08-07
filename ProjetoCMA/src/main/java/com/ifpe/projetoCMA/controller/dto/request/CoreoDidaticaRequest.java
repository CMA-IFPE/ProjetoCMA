package com.ifpe.projetoCMA.controller.dto.request;

public record CoreoDidaticaRequest(
		String metaaprendizagem,
		String metodologiaativa,
		String nomeDisciplina,
		String conteudo,
		Integer quantidadeaulas,
		Integer duracaoaula,
		String modalidadeaula,
		String opsfpip
		
		) {

}
