package com.combus_api.combus.model.dto;

import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoBomba(@NotNull Long id, String nomeDaBomba, Long tipoCombustivelId) {
}

