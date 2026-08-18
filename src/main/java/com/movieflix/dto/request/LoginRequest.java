package com.movieflix.dto.request;


public record LoginRequest(
        String email,
        String password
) {
}
