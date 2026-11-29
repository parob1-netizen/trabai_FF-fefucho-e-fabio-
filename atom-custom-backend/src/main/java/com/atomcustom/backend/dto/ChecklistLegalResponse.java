package com.atomcustom.backend.dto;

import java.util.List;

public record ChecklistLegalResponse(
        String peca,
        boolean seloVerde,
        String statusLegal,
        List<String> documentosNecessarios
) {
}
