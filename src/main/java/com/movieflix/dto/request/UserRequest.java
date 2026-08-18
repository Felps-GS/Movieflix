package com.movieflix.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record UserRequest(
        @NotEmpty(message = "Nome, email e senha são obrigatório")
        String name,
        String email,
        String password
) {
}
