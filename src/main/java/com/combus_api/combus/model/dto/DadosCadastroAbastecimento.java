package com.combus_api.combus.model.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

public record DadosCadastroAbastecimento(@NotNull Long bombaCombustivelId, @NotNull Date dataAbastecimento, @NotNull BigDecimal quantidadeEmValor, Double litragem) {
}

