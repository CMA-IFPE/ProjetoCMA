package com.ifpe.projetoCMA.controller.dto.request;

import java.time.OffsetDateTime;

public record CadastroRequest(String nome, String email, String senha,String usuario, OffsetDateTime dataNascimento, String genero, String papel) {

}
