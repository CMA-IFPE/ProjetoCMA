package com.ifpe.projetoCMA.controller.dto.response;

import java.util.List;

public record VackResponse(long id, Boolean respondido, int visuak, int auditivo, int cinestesico, int leituraEscrita, String estilo, List<String> estiloPuro) {

}
