package com.ifpe.projetoCMA.controller.dto.response;

import java.util.List;

public record LoginResponse(String accessToken, Long axpiresIn, List<String> papeis) {

}
