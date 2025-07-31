package com.ifpe.projetoCMA.controller.dto.response;

import java.util.List;

import com.ifpe.projetoCMA.controller.dto.AspectosDTO;
import com.ifpe.projetoCMA.controller.dto.MaterialDTO;
import com.ifpe.projetoCMA.controller.dto.MomentoDTO;
import com.ifpe.projetoCMA.controller.dto.PlataformaDTO;
import com.ifpe.projetoCMA.controller.dto.RecursosIndividuaDTO;

public record CoreoDidaticaResponse(
		Long id,
		String metaaprendizagem,
		String metodologiaativa,
		String conteudo,
		int quantidadeaulas,
		int duracaoaula,
		String modalidadeaula,
		String opsfpip,
		int quantidadeAlunos,
		String Docente,
		String nomeDisciplina,
		List<MaterialDTO> materiaisdto,
		List<PlataformaDTO> prataformasdigitaisdto,
		List<MomentoDTO> momentosdto,
		List<RecursosIndividuaDTO> recursosIndividuadto,
		List<AspectosDTO> aspectosdto,
		String dataCriacao
		) {

}
