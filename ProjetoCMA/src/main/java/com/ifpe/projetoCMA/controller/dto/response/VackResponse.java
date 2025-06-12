package com.ifpe.projetoCMA.controller.dto.response;

public record VackResponse(long id, Boolean respondido, int visuak, int auditivo, int cinestesico, int leituraEscrita, String estilo, String estiloPuro) {

}
