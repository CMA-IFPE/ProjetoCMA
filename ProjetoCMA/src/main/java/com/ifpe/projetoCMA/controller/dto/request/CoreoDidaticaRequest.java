package com.ifpe.projetoCMA.controller.dto.request;

import java.util.List;

import com.ifpe.projetoCMA.controller.dto.AspectosDTO;
import com.ifpe.projetoCMA.controller.dto.MaterialDTO;
import com.ifpe.projetoCMA.controller.dto.MomentoDTO;
import com.ifpe.projetoCMA.controller.dto.PlataformaDTO;
import com.ifpe.projetoCMA.controller.dto.RecursosIndividuaDTO;
import com.ifpe.projetoCMA.entity.RecursosIndividua;

public record CoreoDidaticaRequest(
		String metaaprendizagem,
		String metodologiaativa,
		String nomeDisciplina,
		String conteudo,
		Integer quantidadeaulas,
		Integer duracaoaula,
		String modalidadeaula,
		String opsfpip,
		Boolean acesso,
		List<AspectosDTO> aspectosdto,
		List<MaterialDTO> materiaisdto,
		List<PlataformaDTO> prataformasdigitaisdto,
		List<RecursosIndividuaDTO> recursosIndividuadto,
		List<MomentoDTO> momentosdto
		
		) {

}
