package com.ifpe.projetoCMA.controller.dto.request;

public record CoreoDidaticaRequest(
		String metaaprendizagem,
		String metodologiaativa,
		String conteudo,
		int quantidadeaulas,
		int duracaoaula,
		String modalidadeaula,
		String opsfpip
		
		) {

}
