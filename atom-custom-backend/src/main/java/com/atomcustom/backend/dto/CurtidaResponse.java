package com.atomcustom.backend.dto;

public record CurtidaResponse(
        Long pecaId,
        Long usuarioId,
        boolean curtido,
        int totalLikes
) {
}
