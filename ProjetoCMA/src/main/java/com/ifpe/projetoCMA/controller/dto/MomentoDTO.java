package com.ifpe.projetoCMA.controller.dto;

import java.util.List;

import com.ifpe.projetoCMA.entity.metodo;

public record MomentoDTO(List<MetodoDTO> metodos,int duracao, String acaoCognitiva, String avaliacao, String criterioAvaliacao ) {

}
