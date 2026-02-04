package com.combus_api.combus.model.dto;

import jakarta.validation.constraints.NotNull;

public record DadosCadastroBomba(@NotNull String nomeDaBomba, @NotNull Long tipoCombustivelId) {
}

