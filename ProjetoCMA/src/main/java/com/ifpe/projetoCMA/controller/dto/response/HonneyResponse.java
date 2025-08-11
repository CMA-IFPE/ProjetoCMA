package com.ifpe.projetoCMA.controller.dto.response;

import java.util.List;

public record HonneyResponse(Long id,	 Boolean respondido, Integer pragmatico, Integer teorico, Integer ativo, Integer referido, String estilo, List<String> estiloPuro) {

}
